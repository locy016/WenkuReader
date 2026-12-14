@file:JvmName("AndroidReaderNavigationTargets")

package com.aryan.reader.paginatedreader

import com.aryan.reader.shared.SearchResult

// Imported TXT parts can hold many headings in one preformatted paragraph. Keep the
// original block and source offsets so saved positions still resolve after repagination.
internal fun splitAtTxtChapterHeadings(block: ContentBlock, anchors: Set<String>): List<ContentBlock> {
    if (block !is ParagraphBlock) return listOf(block)
    val text = block.content
    val headings = text.getStringAnnotations("ID", 0, text.length)
        .filter { it.item in anchors && it.start < text.length }
        .map { it.start }.distinct().sorted()
    if (headings.isEmpty()) return listOf(block)

    val starts = if (headings.first() == 0) headings else listOf(0) + headings
    return starts.mapIndexed { index, start ->
        val end = starts.getOrNull(index + 1) ?: text.length
        block.copy(
            content = text.subSequence(start, end),
            style = if (start == headings.first() || index > 0) block.style.copy(breakBefore = "page") else block.style,
            elementId = block.elementId.takeIf { start == 0 },
            startCharOffsetInSource = block.startCharOffsetInSource + start,
            endCharOffsetInSource = if (end == text.length) block.endCharOffsetInSource else block.startCharOffsetInSource + end
        )
    }
}

internal fun flattenTextContentBlocksForNavigation(blocks: List<ContentBlock>): List<TextContentBlock> {
    return flattenTextContentBlocksForSharedNavigation(blocks)
}

internal fun findLocatorForSearchResultInBlocks(
    result: SearchResult,
    blocks: List<ContentBlock>
): Locator? {
    return findSharedNavigationTargetForSearchResult(result, blocks)
}

internal fun findLocatorForAnchorInBlocks(
    chapterIndex: Int,
    anchor: String?,
    blocks: List<ContentBlock>
): Locator? {
    return findSharedNavigationTargetForAnchor(chapterIndex, anchor, blocks)
}
