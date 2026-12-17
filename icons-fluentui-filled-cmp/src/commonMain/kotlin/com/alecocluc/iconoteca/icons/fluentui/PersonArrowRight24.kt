package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonArrowRight24: ImageVector
    get() {
        if (_PersonArrowRight24 != null) {
            return _PersonArrowRight24!!
        }
        _PersonArrowRight24 = ImageVector.Builder(
            name = "PersonArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 17.5f)
                curveToRelative(0f, -1.29f, 0.38f, -2.49f, 1.02f, -3.5f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveTo(4.06f, 20.92f, 6.58f, 22f, 10f, 22f)
                curveToRelative(0.93f, 0f, 1.8f, -0.08f, 2.6f, -0.24f)
                arcTo(6.47f, 6.47f, 0f, false, true, 11f, 17.5f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(13f, 15.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-4.65f, -2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(19.29f, 17f)
                horizontalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(4.3f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.34f)
                verticalLineToRelative(-0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.36f)
                lineToRelative(-2.5f, -2.5f)
                close()
            }
        }.build()
        return _PersonArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArrowRight24: ImageVector? = null
