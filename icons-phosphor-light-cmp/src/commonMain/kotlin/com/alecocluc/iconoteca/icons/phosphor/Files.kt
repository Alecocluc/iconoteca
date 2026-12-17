package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Files: ImageVector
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
                moveTo(212.24f, 67.76f)
                lineToRelative(-40f, -40f)
                arcTo(6f, 6f, 0f, false, false, 168f, 26f)
                horizontalLineTo(88f)
                arcTo(14f, 14f, 0f, false, false, 74f, 40f)
                verticalLineTo(58f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 72f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(168f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(198f)
                horizontalLineToRelative(18f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(72f)
                arcTo(6f, 6f, 0f, false, false, 212.24f, 67.76f)
                close()
                moveTo(170f, 216f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(77.51f)
                lineTo(170f, 106.49f)
                close()
                moveToRelative(32f, -32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(182f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -1.76f, -4.24f)
                lineToRelative(-40f, -40f)
                arcTo(6f, 6f, 0f, false, false, 136f, 58f)
                horizontalLineTo(86f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(77.51f)
                lineTo(202f, 74.49f)
                close()
                moveToRelative(-60f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, true, 142f, 152f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, true, 142f, 184f)
                close()
            }
        }.build()
        return _Files!!
    }

@Suppress("ObjectPropertyName")
private var _Files: ImageVector? = null
