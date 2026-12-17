package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonSupport24: ImageVector
    get() {
        if (_PersonSupport24 != null) {
            return _PersonSupport24!!
        }
        _PersonSupport24 = ImageVector.Builder(
            name = "PersonSupport24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.15f, 14.77f)
                verticalLineToRelative(-0.02f)
                arcToRelative(7f, 7f, 0f, false, true, -0.4f, -0.12f)
                horizontalLineToRelative(-0.02f)
                arcTo(6.97f, 6.97f, 0f, false, true, 5f, 8f)
                arcToRelative(7f, 7f, 0f, false, true, 13.96f, -0.75f)
                curveToRelative(0.04f, 0.41f, -0.3f, 0.75f, -0.71f, 0.75f)
                reflectiveCurveToRelative(-0.74f, -0.34f, -0.8f, -0.75f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -7.28f, 5.94f)
                arcTo(2f, 2f, 0f, false, true, 14f, 14f)
                arcToRelative(2f, 2f, 0f, false, true, -3.85f, 0.77f)
                close()
                moveTo(9.13f, 16f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -3.14f, -1.99f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveTo(6.06f, 20.92f, 8.58f, 22f, 12f, 22f)
                reflectiveCurveToRelative(5.94f, -1.07f, 7.5f, -3.23f)
                curveToRelative(0.32f, -0.47f, 0.5f, -1.03f, 0.5f, -1.6f)
                verticalLineToRelative(-0.92f)
                curveTo(20f, 15f, 19f, 14f, 17.75f, 14f)
                horizontalLineTo(15.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -6.37f, 2f)
                close()
                moveTo(16f, 8f)
                arcToRelative(4f, 4f, 0f, true, false, -6.24f, 3.31f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, 4.48f, 0f)
                arcTo(4f, 4f, 0f, false, false, 16f, 8f)
                close()
            }
        }.build()
        return _PersonSupport24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSupport24: ImageVector? = null
