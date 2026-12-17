package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Handyman: ImageVector
    get() {
        if (_Handyman != null) {
            return _Handyman!!
        }
        _Handyman = ImageVector.Builder(
            name = "Handyman",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(8.66f, 14.64f)
                lineToRelative(-4.25f, 4.24f)
                lineToRelative(0.71f, 0.71f)
                lineToRelative(4.24f, -4.25f)
                lineToRelative(-0.7f, -0.7f)
                close()
                moveToRelative(5.936f, 0.705f)
                lineToRelative(0.707f, -0.707f)
                lineToRelative(4.242f, 4.243f)
                lineToRelative(-0.707f, 0.707f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.67f, 18.17f)
                lineToRelative(-5.3f, -5.3f)
                horizontalLineToRelative(-0.99f)
                lineToRelative(-2.54f, 2.54f)
                verticalLineToRelative(0.99f)
                lineToRelative(5.3f, 5.3f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(2.12f, -2.12f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                close()
                moveToRelative(-2.83f, 1.42f)
                lineToRelative(-4.24f, -4.24f)
                lineToRelative(0.71f, -0.71f)
                lineToRelative(4.24f, 4.24f)
                lineToRelative(-0.71f, 0.71f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.34f, 10.19f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -4.24f)
                lineToRelative(-3.54f, -3.54f)
                lineToRelative(-1.41f, 1.41f)
                verticalLineTo(1.71f)
                lineToRelative(-0.7f, -0.71f)
                lineToRelative(-3.54f, 3.54f)
                lineToRelative(0.71f, 0.71f)
                horizontalLineToRelative(2.83f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(-2.89f, 2.89f)
                lineToRelative(-4.13f, -4.13f)
                verticalLineTo(5.06f)
                lineTo(4.83f, 2.04f)
                lineTo(2f, 4.87f)
                lineTo(5.03f, 7.9f)
                horizontalLineToRelative(1.41f)
                lineToRelative(4.13f, 4.13f)
                lineToRelative(-0.85f, 0.85f)
                horizontalLineTo(7.6f)
                lineToRelative(-5.3f, 5.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(2.12f, 2.12f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(5.3f, -5.3f)
                verticalLineToRelative(-2.12f)
                lineToRelative(5.15f, -5.15f)
                lineToRelative(1.06f, 1.05f)
                close()
                moveToRelative(-7.98f, 5.15f)
                lineToRelative(-4.24f, 4.24f)
                lineToRelative(-0.71f, -0.71f)
                lineToRelative(4.24f, -4.24f)
                lineToRelative(0.71f, 0.71f)
                close()
            }
        }.build()
        return _Handyman!!
    }

@Suppress("ObjectPropertyName")
private var _Handyman: ImageVector? = null
