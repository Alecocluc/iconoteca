package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArchiveTray: ImageVector
    get() {
        if (_ArchiveTray != null) {
            return _ArchiveTray!!
        }
        _ArchiveTray = ImageVector.Builder(
            name = "ArchiveTray",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                verticalLineTo(160f)
                horizontalLineTo(179.31f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 2.34f)
                lineToRelative(-19.31f, 19.32f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, 2.34f)
                horizontalLineTo(107.31f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -2.34f)
                lineTo(82.34f, 162.34f)
                arcTo(8f, 8f, 0f, false, false, 76.68f, 160f)
                horizontalLineTo(40f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveToRelative(0f, 16f)
                verticalLineTo(152f)
                horizontalLineToRelative(-28.7f)
                arcTo(15.86f, 15.86f, 0f, false, false, 168f, 156.69f)
                lineTo(148.69f, 176f)
                horizontalLineTo(107.31f)
                lineTo(88f, 156.68f)
                arcTo(15.89f, 15.89f, 0f, false, false, 76.69f, 152f)
                horizontalLineTo(48f)
                verticalLineTo(48f)
                close()
                moveToRelative(0f, 160f)
                horizontalLineTo(48f)
                verticalLineTo(168f)
                horizontalLineTo(76.69f)
                lineTo(96f, 187.32f)
                arcTo(15.89f, 15.89f, 0f, false, false, 107.31f, 192f)
                horizontalLineToRelative(41.38f)
                arcTo(15.86f, 15.86f, 0f, false, false, 160f, 187.31f)
                lineTo(179.31f, 168f)
                horizontalLineTo(208f)
                verticalLineToRelative(40f)
                close()
                moveTo(90.34f, 125.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(120f, 132.69f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(60.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
            }
        }.build()
        return _ArchiveTray!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveTray: ImageVector? = null
