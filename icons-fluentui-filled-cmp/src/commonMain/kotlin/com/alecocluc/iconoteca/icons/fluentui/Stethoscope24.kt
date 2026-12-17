package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Stethoscope24: ImageVector
    get() {
        if (_Stethoscope24 != null) {
            return _Stethoscope24!!
        }
        _Stethoscope24 = ImageVector.Builder(
            name = "Stethoscope24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineTo(9f)
                curveToRelative(0f, 1.74f, 0.61f, 3.26f, 1.71f, 4.34f)
                curveToRelative(0.87f, 0.86f, 2.01f, 1.4f, 3.29f, 1.59f)
                verticalLineToRelative(0.82f)
                arcToRelative(6.25f, 6.25f, 0f, true, false, 12.5f, 0f)
                verticalLineToRelative(-0.66f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(0.66f)
                arcToRelative(4.25f, 4.25f, 0f, true, true, -8.5f, 0f)
                verticalLineToRelative(-0.82f)
                arcToRelative(5.82f, 5.82f, 0f, false, false, 3.29f, -1.6f)
                arcTo(5.97f, 5.97f, 0f, false, false, 14f, 9f)
                verticalLineTo(3.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1f)
                verticalLineTo(9f)
                curveToRelative(0f, 1.26f, -0.44f, 2.24f, -1.11f, 2.91f)
                arcTo(4.02f, 4.02f, 0f, false, true, 8f, 13f)
                curveToRelative(-1.22f, 0f, -2.2f, -0.42f, -2.89f, -1.09f)
                arcTo(3.98f, 3.98f, 0f, false, true, 4f, 9f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(15.5f, 8.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _Stethoscope24!!
    }

@Suppress("ObjectPropertyName")
private var _Stethoscope24: ImageVector? = null
