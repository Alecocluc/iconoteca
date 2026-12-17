package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TextHSix: ImageVector
    get() {
        if (_TextHSix != null) {
            return _TextHSix!!
        }
        _TextHSix = ImageVector.Builder(
            name = "TextHSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 64f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                horizontalLineTo(232f)
                arcTo(8f, 8f, 0f, false, true, 240f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 56f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(124f)
                horizontalLineTo(48f)
                verticalLineToRelative(52f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(52f)
                horizontalLineToRelative(88f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(96f, 124f)
                arcToRelative(36f, 36f, 0f, true, true, -67.34f, -17.68f)
                curveToRelative(0.07f, -0.14f, 0.14f, -0.28f, 0.22f, -0.42f)
                lineToRelative(32.25f, -54f)
                arcToRelative(8f, 8f, 0f, false, true, 13.74f, 8.2f)
                lineToRelative(-16.69f, 28f)
                curveToRelative(0.6f, 0f, 1.21f, -0.05f, 1.82f, -0.05f)
                arcTo(36f, 36f, 0f, false, true, 248f, 180f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, 20f)
                arcTo(20f, 20f, 0f, false, false, 232f, 180f)
                close()
            }
        }.build()
        return _TextHSix!!
    }

@Suppress("ObjectPropertyName")
private var _TextHSix: ImageVector? = null
