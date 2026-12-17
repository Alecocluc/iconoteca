package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonArrowRight16: ImageVector
    get() {
        if (_PersonArrowRight16 != null) {
            return _PersonArrowRight16!!
        }
        _PersonArrowRight16 = ImageVector.Builder(
            name = "PersonArrowRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.33f, 6.92f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 3.3f, -1.85f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -3.3f, 1.85f)
                close()
                moveTo(5f, 10.5f)
                curveToRelative(0f, -0.9f, 0.22f, -1.75f, 0.6f, -2.5f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 8f, 2f, 8.67f, 2f, 9.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.8f, 1.55f, 3.65f, 4.22f, 3.96f)
                arcTo(5.48f, 5.48f, 0f, false, true, 5f, 10.5f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(11.29f, 10f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _PersonArrowRight16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArrowRight16: ImageVector? = null
