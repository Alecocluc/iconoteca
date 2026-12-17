package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Files: ImageVector
    get() {
        if (_Files != null) {
            return _Files!!
        }
        _Files = ImageVector.Builder(
            name = "Files",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.49f, 59.51f)
                lineToRelative(-40f, -40f)
                arcTo(12f, 12f, 0f, false, false, 172f, 16f)
                horizontalLineTo(92f)
                arcTo(20f, 20f, 0f, false, false, 72f, 36f)
                verticalLineTo(56f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 76f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(164f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(196f)
                horizontalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(68f)
                arcTo(12f, 12f, 0f, false, false, 220.49f, 59.51f)
                close()
                moveTo(160f, 212f)
                horizontalLineTo(60f)
                verticalLineTo(80f)
                horizontalLineToRelative(67f)
                lineToRelative(33f, 33f)
                close()
                moveToRelative(40f, -40f)
                horizontalLineTo(184f)
                verticalLineTo(108f)
                arcToRelative(12f, 12f, 0f, false, false, -3.51f, -8.49f)
                lineToRelative(-40f, -40f)
                arcTo(12f, 12f, 0f, false, false, 132f, 56f)
                horizontalLineTo(96f)
                verticalLineTo(40f)
                horizontalLineToRelative(71f)
                lineToRelative(33f, 33f)
                close()
                moveToRelative(-56f, -28f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(44f)
                arcTo(12f, 12f, 0f, false, true, 144f, 144f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(44f)
                arcTo(12f, 12f, 0f, false, true, 144f, 184f)
                close()
            }
        }.build()
        return _Files!!
    }

@Suppress("ObjectPropertyName")
private var _Files: ImageVector? = null
