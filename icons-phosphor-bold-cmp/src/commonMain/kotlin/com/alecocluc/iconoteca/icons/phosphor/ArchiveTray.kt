package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArchiveTray: ImageVector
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
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 24f)
                verticalLineToRelative(96f)
                horizontalLineTo(179.31f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, -14.14f, 5.86f)
                lineTo(147f, 172f)
                horizontalLineTo(109f)
                lineTo(90.83f, 153.86f)
                arcTo(19.86f, 19.86f, 0f, false, false, 76.69f, 148f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                close()
                moveTo(52f, 204f)
                verticalLineTo(172f)
                horizontalLineTo(75f)
                lineToRelative(18.14f, 18.14f)
                arcTo(19.86f, 19.86f, 0f, false, false, 107.31f, 196f)
                horizontalLineToRelative(41.38f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 14.14f, -5.86f)
                lineTo(181f, 172f)
                horizontalLineToRelative(23f)
                verticalLineToRelative(32f)
                close()
                moveToRelative(35.51f, -79.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(116f, 119f)
                verticalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(43f)
                lineToRelative(11.51f, -11.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                close()
            }
        }.build()
        return _ArchiveTray!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveTray: ImageVector? = null
