package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LinkSimpleHorizontalBreak: ImageVector
    get() {
        if (_LinkSimpleHorizontalBreak != null) {
            return _LinkSimpleHorizontalBreak!!
        }
        _LinkSimpleHorizontalBreak = ImageVector.Builder(
            name = "LinkSimpleHorizontalBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 128f)
                horizontalLineToRelative(0f)
                arcToRelative(48f, 48f, 0f, false, true, -48f, 48f)
                horizontalLineTo(64f)
                arcToRelative(48f, 48f, 0f, false, true, -48f, -48f)
                horizontalLineToRelative(0f)
                arcTo(48f, 48f, 0f, false, true, 64f, 80f)
                horizontalLineTo(192f)
                arcTo(48f, 48f, 0f, false, true, 240f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 128f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(64f)
                arcTo(56f, 56f, 0f, false, true, 64f, 72f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(64f)
                arcTo(40f, 40f, 0f, false, false, 24f, 128f)
                close()
                moveTo(192f, 72f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(40f, 40f, 0f, false, true, 0f, 80f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(56f, 56f, 0f, false, false, 0f, -112f)
                close()
            }
        }.build()
        return _LinkSimpleHorizontalBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimpleHorizontalBreak: ImageVector? = null
