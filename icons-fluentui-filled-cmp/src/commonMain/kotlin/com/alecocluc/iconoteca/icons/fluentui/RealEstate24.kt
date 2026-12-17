package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RealEstate24: ImageVector
    get() {
        if (_RealEstate24 != null) {
            return _RealEstate24!!
        }
        _RealEstate24 = ImageVector.Builder(
            name = "RealEstate24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 21.5f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(0.96f)
                horizontalLineToRelative(16.98f)
                arcToRelative(1.02f, 1.02f, 0f, false, true, 0f, 2.04f)
                horizontalLineTo(4f)
                verticalLineToRelative(15.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(3f, -14f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(14f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 16.25f, 19f)
                horizontalLineToRelative(-7.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5f, 15.25f)
                verticalLineTo(7.5f)
                close()
                moveToRelative(4.35f, 4.2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.35f, 0.76f)
                verticalLineToRelative(3.04f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineTo(14.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3.04f)
                arcToRelative(1f, 1f, 0f, false, false, -0.35f, -0.76f)
                lineToRelative(-2.82f, -2.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0f)
                lineTo(9.35f, 11.7f)
                close()
            }
        }.build()
        return _RealEstate24!!
    }

@Suppress("ObjectPropertyName")
private var _RealEstate24: ImageVector? = null
