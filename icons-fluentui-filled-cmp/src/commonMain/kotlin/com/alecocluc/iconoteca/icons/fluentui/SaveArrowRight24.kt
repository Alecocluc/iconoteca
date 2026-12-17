package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SaveArrowRight24: ImageVector
    get() {
        if (_SaveArrowRight24 != null) {
            return _SaveArrowRight24!!
        }
        _SaveArrowRight24 = ImageVector.Builder(
            name = "SaveArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                horizontalLineToRelative(-1f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 5.75f)
                verticalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5.75f, 21f)
                horizontalLineTo(6f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(4.81f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, 7.94f, -0.73f)
                verticalLineTo(8.3f)
                curveToRelative(0f, -0.87f, -0.34f, -1.7f, -0.95f, -2.3f)
                lineTo(18f, 3.95f)
                curveToRelative(-0.6f, -0.6f, -1.41f, -0.94f, -2.26f, -0.95f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(9f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(3f)
                close()
                moveToRelative(1.5f, 11.25f)
                horizontalLineToRelative(3.62f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, 0.15f, 6.75f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(6f, -11.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(3f)
                horizontalLineToRelative(6f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-8.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(19.29f, 17f)
                horizontalLineTo(14.5f)
                close()
            }
        }.build()
        return _SaveArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _SaveArrowRight24: ImageVector? = null
