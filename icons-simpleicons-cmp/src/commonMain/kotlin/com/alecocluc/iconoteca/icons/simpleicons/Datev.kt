package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Datev: ImageVector
    get() {
        if (_Datev != null) {
            return _Datev!!
        }
        _Datev = ImageVector.Builder(
            name = "Datev",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0.165f)
                verticalLineToRelative(16.9174f)
                horizontalLineToRelative(23.9147f)
                verticalLineTo(0.1651f)
                close()
                moveToRelative(0.017f, 18.1842f)
                verticalLineToRelative(5.4857f)
                horizontalLineToRelative(1.9809f)
                curveToRelative(1.4754f, 0f, 2.7429f, -1.1832f, 2.7429f, -2.7005f)
                curveToRelative(-0.042f, -1.686f, -1.0982f, -2.7852f, -2.5736f, -2.7852f)
                close()
                moveToRelative(6.62f, 0f)
                lineToRelative(-2.1079f, 5.4857f)
                horizontalLineTo(5.706f)
                lineToRelative(1.6422f, -4.3428f)
                lineToRelative(1.3546f, 3.454f)
                horizontalLineToRelative(-1.524f)
                verticalLineToRelative(0.8888f)
                horizontalLineToRelative(3.0392f)
                lineToRelative(-2.1502f, -5.4857f)
                close()
                moveToRelative(2.6498f, 0f)
                verticalLineToRelative(0.9312f)
                horizontalLineToRelative(1.7778f)
                verticalLineToRelative(4.5545f)
                horizontalLineToRelative(1.219f)
                verticalLineToRelative(-4.5545f)
                horizontalLineToRelative(1.727f)
                verticalLineToRelative(-0.9312f)
                close()
                moveToRelative(5.1894f, 0f)
                verticalLineToRelative(5.4857f)
                horizontalLineToRelative(3.7926f)
                verticalLineToRelative(-0.8889f)
                horizontalLineToRelative(-2.6159f)
                verticalLineToRelative(-1.5153f)
                horizontalLineToRelative(2.3196f)
                verticalLineToRelative(-0.9313f)
                horizontalLineToRelative(-2.3196f)
                verticalLineToRelative(-1.219f)
                horizontalLineToRelative(2.4889f)
                verticalLineToRelative(-0.9312f)
                close()
                moveToRelative(3.962f, 0f)
                lineToRelative(2.1502f, 5.4857f)
                horizontalLineToRelative(1.3037f)
                lineTo(24f, 18.3492f)
                horizontalLineToRelative(-2.9037f)
                verticalLineToRelative(0.9312f)
                horizontalLineToRelative(1.3884f)
                lineToRelative(-1.2699f, 3.327f)
                lineToRelative(-1.5577f, -4.2582f)
                close()
                moveToRelative(-17.2869f, 0.9312f)
                horizontalLineToRelative(0.9313f)
                curveToRelative(0.9271f, 0f, 1.5576f, 0.6735f, 1.5153f, 1.8117f)
                curveToRelative(-0.042f, 1.1804f, -0.8425f, 1.8116f, -1.8116f, 1.8116f)
                horizontalLineToRelative(-0.635f)
                close()
            }
        }.build()
        return _Datev!!
    }

@Suppress("ObjectPropertyName")
private var _Datev: ImageVector? = null
