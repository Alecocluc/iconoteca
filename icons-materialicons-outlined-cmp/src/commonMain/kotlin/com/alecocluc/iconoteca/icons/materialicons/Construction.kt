package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Construction: ImageVector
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
                moveToRelative(13.783f, 15.172f)
                lineToRelative(2.121f, -2.121f)
                lineToRelative(5.996f, 5.996f)
                lineToRelative(-2.121f, 2.121f)
                close()
                moveTo(17.5f, 10f)
                curveToRelative(1.93f, 0f, 3.5f, -1.57f, 3.5f, -3.5f)
                curveToRelative(0f, -0.58f, -0.16f, -1.12f, -0.41f, -1.6f)
                lineToRelative(-2.7f, 2.7f)
                lineToRelative(-1.49f, -1.49f)
                lineToRelative(2.7f, -2.7f)
                curveToRelative(-0.48f, -0.25f, -1.02f, -0.41f, -1.6f, -0.41f)
                curveTo(15.57f, 3f, 14f, 4.57f, 14f, 6.5f)
                curveToRelative(0f, 0.41f, 0.08f, 0.8f, 0.21f, 1.16f)
                lineToRelative(-1.85f, 1.85f)
                lineToRelative(-1.78f, -1.78f)
                lineToRelative(0.71f, -0.71f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(12f, 3.49f)
                arcToRelative(3f, 3f, 0f, false, false, -4.24f, 0f)
                lineTo(4.22f, 7.03f)
                lineToRelative(1.41f, 1.41f)
                horizontalLineTo(2.81f)
                lineToRelative(-0.71f, 0.71f)
                lineToRelative(3.54f, 3.54f)
                lineToRelative(0.71f, -0.71f)
                verticalLineTo(9.15f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(0.71f, -0.71f)
                lineToRelative(1.78f, 1.78f)
                lineToRelative(-7.41f, 7.41f)
                lineToRelative(2.12f, 2.12f)
                lineTo(16.34f, 9.79f)
                curveToRelative(0.36f, 0.13f, 0.75f, 0.21f, 1.16f, 0.21f)
                close()
            }
        }.build()
        return _Construction!!
    }

@Suppress("ObjectPropertyName")
private var _Construction: ImageVector? = null
