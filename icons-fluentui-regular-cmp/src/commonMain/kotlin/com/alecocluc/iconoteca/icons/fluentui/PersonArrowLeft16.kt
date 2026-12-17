package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonArrowLeft16: ImageVector
    get() {
        if (_PersonArrowLeft16 != null) {
            return _PersonArrowLeft16!!
        }
        _PersonArrowLeft16 = ImageVector.Builder(
            name = "PersonArrowLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.22f, 13.96f)
                curveTo(3.55f, 13.66f, 2f, 11.8f, 2f, 10f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(2.1f)
                curveToRelative(-0.16f, 0.32f, -0.3f, 0.65f, -0.4f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.13f, 0.88f, 2.33f, 2.5f, 2.8f)
                curveToRelative(0.2f, 0.42f, 0.44f, 0.8f, 0.72f, 1.16f)
                close()
                moveToRelative(3.4f, -8.9f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -3.3f, 1.86f)
                curveToRelative(0.32f, -0.37f, 0.68f, -0.7f, 1.08f, -0.97f)
                arcToRelative(1.76f, 1.76f, 0f, false, true, -2.15f, -1.7f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3f, 1.23f)
                curveToRelative(0.43f, -0.2f, 0.89f, -0.33f, 1.38f, -0.41f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-6.85f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, 0.35f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(9.71f, 11f)
                horizontalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(9.7f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                close()
            }
        }.build()
        return _PersonArrowLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArrowLeft16: ImageVector? = null
