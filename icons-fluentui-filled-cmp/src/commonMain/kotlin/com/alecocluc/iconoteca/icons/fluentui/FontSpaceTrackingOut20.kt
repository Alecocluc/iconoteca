package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FontSpaceTrackingOut20: ImageVector
    get() {
        if (_FontSpaceTrackingOut20 != null) {
            return _FontSpaceTrackingOut20!!
        }
        _FontSpaceTrackingOut20 = ImageVector.Builder(
            name = "FontSpaceTrackingOut20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                curveToRelative(0.31f, 0f, 0.59f, 0.2f, 0.7f, 0.48f)
                lineToRelative(3.25f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.53f)
                lineTo(7.78f, 9.5f)
                horizontalLineTo(4.22f)
                lineToRelative(-0.77f, 2.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.53f)
                lineToRelative(3.25f, -8.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 2f)
                close()
                moveTo(4.8f, 8f)
                horizontalLineToRelative(2.4f)
                lineTo(6f, 4.85f)
                lineTo(4.8f, 8f)
                close()
                moveToRelative(9.88f, 5.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.07f)
                lineToRelative(2f, 1.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.13f)
                lineToRelative(-2f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.99f, -1.12f)
                lineToRelative(0.5f, -0.44f)
                horizontalLineTo(4.75f)
                lineToRelative(0.5f, 0.44f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1f, 1.12f)
                lineToRelative(-2f, -1.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.13f)
                lineToRelative(2f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, 1.12f)
                lineToRelative(-0.5f, 0.44f)
                horizontalLineToRelative(10.5f)
                lineToRelative(-0.5f, -0.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -1.05f)
                close()
                moveToRelative(0.02f, -1.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-3.25f, -8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.4f, -0.53f)
                lineTo(14f, 9.15f)
                lineToRelative(2.55f, -6.66f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.4f, 0.53f)
                lineToRelative(-3.25f, 8.5f)
                close()
            }
        }.build()
        return _FontSpaceTrackingOut20!!
    }

@Suppress("ObjectPropertyName")
private var _FontSpaceTrackingOut20: ImageVector? = null
