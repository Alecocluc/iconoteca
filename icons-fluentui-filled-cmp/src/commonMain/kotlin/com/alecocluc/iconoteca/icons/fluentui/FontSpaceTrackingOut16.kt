package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FontSpaceTrackingOut16: ImageVector
    get() {
        if (_FontSpaceTrackingOut16 != null) {
            return _FontSpaceTrackingOut16!!
        }
        _FontSpaceTrackingOut16 = ImageVector.Builder(
            name = "FontSpaceTrackingOut16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.7f, 8.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-2.24f, -5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.38f, -0.56f)
                lineTo(11f, 6.27f)
                lineToRelative(1.56f, -3.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.39f, 0.56f)
                lineToRelative(-2.26f, 5.5f)
                close()
                moveTo(5f, 2f)
                curveToRelative(0.3f, 0f, 0.58f, 0.18f, 0.7f, 0.47f)
                lineToRelative(2.24f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, 0.56f)
                lineTo(6.13f, 7.5f)
                horizontalLineTo(3.87f)
                lineToRelative(-0.43f, 1.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.56f)
                lineToRelative(2.25f, -5.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5f, 2f)
                close()
                moveToRelative(0.52f, 4f)
                lineTo(5f, 4.73f)
                lineTo(4.48f, 6f)
                horizontalLineToRelative(1.04f)
                close()
                moveToRelative(5.95f, 4.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(1.25f, 1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.06f)
                lineToRelative(-1.25f, 1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.09f, -1.03f)
                horizontalLineTo(4.56f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.09f, 1.03f)
                lineToRelative(-1.25f, -1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(1.25f, -1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.09f, 1.03f)
                horizontalLineToRelative(6.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.03f, -1.03f)
                close()
            }
        }.build()
        return _FontSpaceTrackingOut16!!
    }

@Suppress("ObjectPropertyName")
private var _FontSpaceTrackingOut16: ImageVector? = null
