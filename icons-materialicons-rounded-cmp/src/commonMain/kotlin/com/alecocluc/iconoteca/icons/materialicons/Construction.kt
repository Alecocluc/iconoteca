package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Construction: ImageVector
    get() {
        if (_Construction != null) {
            return _Construction!!
        }
        _Construction = ImageVector.Builder(
            name = "Construction",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.99f, 17.99f)
                lineToRelative(-4.94f, -4.94f)
                lineToRelative(-2.12f, 2.12f)
                lineToRelative(4.94f, 4.94f)
                curveToRelative(0.59f, 0.59f, 1.54f, 0.59f, 2.12f, 0f)
                curveToRelative(0.58f, -0.59f, 0.58f, -1.54f, 0f, -2.12f)
                close()
                moveTo(17.65f, 10f)
                curveToRelative(1.93f, 0f, 3.5f, -1.57f, 3.5f, -3.5f)
                curveToRelative(0f, -0.58f, -0.16f, -1.12f, -0.41f, -1.6f)
                lineToRelative(-2.7f, 2.7f)
                lineToRelative(-1.49f, -1.49f)
                lineToRelative(2.7f, -2.7f)
                curveToRelative(-0.48f, -0.25f, -1.02f, -0.41f, -1.6f, -0.41f)
                curveToRelative(-1.93f, 0f, -3.5f, 1.57f, -3.5f, 3.5f)
                curveToRelative(0f, 0.41f, 0.08f, 0.8f, 0.21f, 1.16f)
                lineToRelative(-1.85f, 1.85f)
                lineToRelative(-1.78f, -1.78f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-0.71f, -0.71f)
                lineToRelative(2.12f, -2.12f)
                arcToRelative(3f, 3f, 0f, false, false, -4.24f, 0f)
                lineTo(5.08f, 6.32f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(0.71f, 0.71f)
                horizontalLineTo(3.25f)
                curveToRelative(-0.19f, 0f, -0.37f, 0.07f, -0.5f, 0.21f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0f, 1f)
                lineToRelative(2.54f, 2.54f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 1f, 0f)
                curveToRelative(0.13f, -0.13f, 0.21f, -0.31f, 0.21f, -0.5f)
                verticalLineTo(9.15f)
                lineToRelative(0.7f, 0.7f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(1.78f, 1.78f)
                lineToRelative(-6.35f, 6.35f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, 0f, 2.12f)
                curveToRelative(0.59f, 0.59f, 1.54f, 0.59f, 2.12f, 0f)
                lineTo(16.48f, 9.79f)
                curveToRelative(0.37f, 0.13f, 0.76f, 0.21f, 1.17f, 0.21f)
                close()
            }
        }.build()
        return _Construction!!
    }

@Suppress("ObjectPropertyName")
private var _Construction: ImageVector? = null
