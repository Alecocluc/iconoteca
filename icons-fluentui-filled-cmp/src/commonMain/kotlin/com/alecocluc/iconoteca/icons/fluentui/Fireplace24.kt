package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Fireplace24: ImageVector
    get() {
        if (_Fireplace24 != null) {
            return _Fireplace24!!
        }
        _Fireplace24 = ImageVector.Builder(
            name = "Fireplace24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, 9f)
                verticalLineToRelative(6.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(11f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, -9f)
                close()
                moveToRelative(-7.5f, 9f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 15f, 0f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(-4.3f)
                arcToRelative(4.16f, 4.16f, 0f, false, false, 1.3f, -3.01f)
                curveToRelative(0f, -1.73f, -0.87f, -2.78f, -1.6f, -3.66f)
                lineToRelative(-0.07f, -0.09f)
                curveToRelative(-0.74f, -0.9f, -1.33f, -1.65f, -1.33f, -2.99f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.95f, -0.72f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.74f, 1.55f)
                curveToRelative(-0.23f, 0.57f, -0.29f, 1.2f, -0.33f, 1.66f)
                verticalLineToRelative(0.13f)
                lineToRelative(-0.07f, 0.5f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, -0.53f, -0.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.89f, 0.1f)
                lineToRelative(-0.01f, 0.01f)
                lineToRelative(-0.02f, 0.02f)
                arcToRelative(2.53f, 2.53f, 0f, false, false, -0.23f, 0.25f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, -1.23f, 3.5f)
                curveToRelative(0f, 1.19f, 0.49f, 2.25f, 1.3f, 3.02f)
                horizontalLineTo(4.5f)
                verticalLineTo(11f)
                close()
                moveToRelative(-1.75f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
            }
        }.build()
        return _Fireplace24!!
    }

@Suppress("ObjectPropertyName")
private var _Fireplace24: ImageVector? = null
