package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeSplit24: ImageVector
    get() {
        if (_HomeSplit24 != null) {
            return _HomeSplit24!!
        }
        _HomeSplit24 = ImageVector.Builder(
            name = "HomeSplit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.45f, 2.53f)
                curveToRelative(-0.84f, -0.7f, -2.06f, -0.7f, -2.9f, 0f)
                lineTo(3.8f, 8.23f)
                curveToRelative(-0.5f, 0.42f, -0.8f, 1.05f, -0.8f, 1.71f)
                verticalLineToRelative(9.31f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-9.3f)
                curveToRelative(0f, -0.67f, -0.3f, -1.3f, -0.8f, -1.73f)
                lineToRelative(-6.75f, -5.69f)
                close()
                moveToRelative(-1.93f, 1.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.96f, 0f)
                lineToRelative(6.75f, 5.7f)
                curveToRelative(0.17f, 0.13f, 0.27f, 0.34f, 0.27f, 0.56f)
                verticalLineToRelative(9.31f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineTo(4.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineToRelative(-9.3f)
                curveToRelative(0f, -0.23f, 0.1f, -0.44f, 0.27f, -0.58f)
                lineToRelative(6.75f, -5.7f)
                close()
                moveToRelative(1.23f, 2.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(12f, 10.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _HomeSplit24!!
    }

@Suppress("ObjectPropertyName")
private var _HomeSplit24: ImageVector? = null
