package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallPause20: ImageVector
    get() {
        if (_CallPause20 != null) {
            return _CallPause20!!
        }
        _CallPause20 = ImageVector.Builder(
            name = "CallPause20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.55f, 2.44f)
                arcToRelative(4.1f, 4.1f, 0f, false, true, 2.99f, -0.32f)
                curveToRelative(0.5f, 0.12f, 0.94f, 0.45f, 1.2f, 0.9f)
                lineToRelative(0.9f, 1.57f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.84f, 3.36f)
                lineToRelative(-0.79f, 0.5f)
                curveToRelative(-0.32f, 0.2f, -0.44f, 0.52f, -0.37f, 0.77f)
                curveToRelative(0.27f, 0.9f, 0.86f, 1.9f, 1.52f, 2.58f)
                curveToRelative(0.19f, 0.2f, 0.54f, 0.25f, 0.9f, 0.05f)
                lineToRelative(0.43f, -0.26f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.44f, 0.94f)
                lineToRelative(0.8f, 1.44f)
                curveToRelative(0.27f, 0.47f, 0.31f, 1.03f, 0.12f, 1.53f)
                arcToRelative(3.9f, 3.9f, 0f, false, true, -1.96f, 2.22f)
                curveToRelative(-0.9f, 0.41f, -1.94f, 0.4f, -2.88f, -0.24f)
                curveToRelative(-1.5f, -1f, -3.3f, -2.68f, -4.94f, -5.48f)
                arcToRelative(13.27f, 13.27f, 0f, false, true, -2.03f, -7.06f)
                arcToRelative(2.87f, 2.87f, 0f, false, true, 1.51f, -2.5f)
                close()
                moveTo(13f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _CallPause20!!
    }

@Suppress("ObjectPropertyName")
private var _CallPause20: ImageVector? = null
