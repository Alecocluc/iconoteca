package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GasPump24: ImageVector
    get() {
        if (_GasPump24 != null) {
            return _GasPump24!!
        }
        _GasPump24 = ImageVector.Builder(
            name = "GasPump24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(0.75f, 4.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(6.75f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4f, 5.75f)
                verticalLineTo(20.5f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(-1.8f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 4f, -2.44f)
                verticalLineToRelative(-5.84f)
                curveToRelative(0f, -0.6f, -0.2f, -1.18f, -0.55f, -1.65f)
                lineToRelative(-1.1f, -1.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.2f, 0.9f)
                lineToRelative(1.1f, 1.47f)
                curveToRelative(0.16f, 0.21f, 0.25f, 0.48f, 0.25f, 0.75f)
                verticalLineToRelative(5.83f)
                arcToRelative(1.24f, 1.24f, 0f, true, true, -2.49f, 0f)
                verticalLineTo(14.5f)
                lineToRelative(-0.01f, -0.12f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 14.25f, 3f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(8.75f, 17.5f)
                horizontalLineToRelative(-10f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.7f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(20.5f)
                close()
            }
        }.build()
        return _GasPump24!!
    }

@Suppress("ObjectPropertyName")
private var _GasPump24: ImageVector? = null
