package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BugBeetle: ImageVector
    get() {
        if (_BugBeetle != null) {
            return _BugBeetle!!
        }
        _BugBeetle = ImageVector.Builder(
            name = "BugBeetle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 104f)
                verticalLineToRelative(48f)
                arcToRelative(72f, 72f, 0f, false, true, -72f, 72f)
                horizontalLineToRelative(0f)
                arcToRelative(72f, 72f, 0f, false, true, -72f, -72f)
                verticalLineTo(104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 144f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(208f)
                verticalLineTo(112f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(207.6f)
                arcToRelative(79.76f, 79.76f, 0f, false, false, -21.44f, -46.85f)
                lineToRelative(19.5f, -19.49f)
                arcToRelative(8f, 8f, 0f, true, false, -11.32f, -11.32f)
                lineToRelative(-20.29f, 20.3f)
                arcToRelative(79.74f, 79.74f, 0f, false, false, -92.1f, 0f)
                lineTo(61.66f, 18.34f)
                arcTo(8f, 8f, 0f, false, false, 50.34f, 29.66f)
                lineToRelative(19.5f, 19.49f)
                arcTo(79.76f, 79.76f, 0f, false, false, 48.4f, 96f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(48f)
                verticalLineToRelative(16f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(48f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 2.7f, 0.14f, 5.37f, 0.4f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(51.68f)
                arcToRelative(80f, 80f, 0f, false, false, 152.64f, 0f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(207.6f)
                curveToRelative(0.26f, -2.63f, 0.4f, -5.3f, 0.4f, -8f)
                close()
                moveTo(128f, 40f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, 63.48f, 56f)
                horizontalLineToRelative(-127f)
                arcTo(64.07f, 64.07f, 0f, false, true, 128f, 40f)
                close()
                moveToRelative(8f, 175.48f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(79.48f)
                arcTo(64.07f, 64.07f, 0f, false, true, 64f, 152f)
                verticalLineTo(112f)
                horizontalLineTo(192f)
                verticalLineToRelative(40f)
                arcTo(64.07f, 64.07f, 0f, false, true, 136f, 215.48f)
                close()
            }
        }.build()
        return _BugBeetle!!
    }

@Suppress("ObjectPropertyName")
private var _BugBeetle: ImageVector? = null
