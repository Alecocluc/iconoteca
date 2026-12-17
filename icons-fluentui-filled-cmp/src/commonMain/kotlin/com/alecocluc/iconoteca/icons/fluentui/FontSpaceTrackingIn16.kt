package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FontSpaceTrackingIn16: ImageVector
    get() {
        if (_FontSpaceTrackingIn16 != null) {
            return _FontSpaceTrackingIn16!!
        }
        _FontSpaceTrackingIn16 = ImageVector.Builder(
            name = "FontSpaceTrackingIn16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 9f)
                curveToRelative(0.3f, 0f, 0.58f, -0.18f, 0.7f, -0.47f)
                lineToRelative(2.24f, -5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.38f, -0.56f)
                lineToRelative(-1.56f, 3.8f)
                lineToRelative(-1.56f, -3.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.38f, 0.56f)
                lineToRelative(2.25f, 5.5f)
                curveToRelative(0.11f, 0.29f, 0.39f, 0.47f, 0.69f, 0.47f)
                close()
                moveTo(6.2f, 2.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-2.24f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, 0.56f)
                lineToRelative(0.43f, -1.03f)
                horizontalLineToRelative(2.26f)
                lineToRelative(0.43f, 1.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, -0.56f)
                lineTo(6.2f, 2.47f)
                close()
                moveToRelative(-0.7f, 2.26f)
                lineTo(6.02f, 6f)
                horizontalLineTo(4.98f)
                lineToRelative(0.52f, -1.27f)
                close()
                moveToRelative(0.03f, 5.49f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.09f, 1.03f)
                horizontalLineTo(2.68f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(1.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.1f, 1.03f)
                lineToRelative(1.24f, -1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.06f)
                lineToRelative(-1.25f, -1.25f)
                close()
                moveToRelative(6f, 3.56f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-1.25f, -1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(1.25f, -1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.11f, 1f)
                horizontalLineToRelative(1.74f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-1.79f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                close()
            }
        }.build()
        return _FontSpaceTrackingIn16!!
    }

@Suppress("ObjectPropertyName")
private var _FontSpaceTrackingIn16: ImageVector? = null
