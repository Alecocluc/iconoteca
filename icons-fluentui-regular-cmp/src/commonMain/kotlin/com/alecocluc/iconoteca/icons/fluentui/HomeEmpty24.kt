package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeEmpty24: ImageVector
    get() {
        if (_HomeEmpty24 != null) {
            return _HomeEmpty24!!
        }
        _HomeEmpty24 = ImageVector.Builder(
            name = "HomeEmpty24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.55f, 2.53f)
                curveToRelative(0.84f, -0.7f, 2.06f, -0.7f, 2.9f, 0f)
                lineToRelative(6.75f, 5.7f)
                curveToRelative(0.5f, 0.42f, 0.8f, 1.05f, 0.8f, 1.72f)
                verticalLineToRelative(8.8f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 21f, 3f, 20f, 3f, 18.75f)
                verticalLineToRelative(-8.8f)
                curveToRelative(0f, -0.67f, 0.3f, -1.3f, 0.8f, -1.72f)
                lineToRelative(6.75f, -5.7f)
                close()
                moveToRelative(1.93f, 1.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.96f, 0f)
                lineToRelative(-6.75f, 5.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.27f, 0.57f)
                verticalLineToRelative(8.8f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-8.8f)
                curveToRelative(0f, -0.22f, -0.1f, -0.43f, -0.27f, -0.58f)
                lineToRelative(-6.75f, -5.7f)
                close()
            }
        }.build()
        return _HomeEmpty24!!
    }

@Suppress("ObjectPropertyName")
private var _HomeEmpty24: ImageVector? = null
