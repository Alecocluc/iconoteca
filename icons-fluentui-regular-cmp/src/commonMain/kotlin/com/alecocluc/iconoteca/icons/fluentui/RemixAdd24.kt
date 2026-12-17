package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RemixAdd24: ImageVector
    get() {
        if (_RemixAdd24 != null) {
            return _RemixAdd24!!
        }
        _RemixAdd24 = ImageVector.Builder(
            name = "RemixAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(12f)
                arcToRelative(10f, 10f, 0f, false, true, 6.61f, 17.5f)
                horizontalLineToRelative(-2.6f)
                arcTo(8.5f, 8.5f, 0f, false, false, 12f, 3.5f)
                horizontalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 2.75f)
                close()
                moveToRelative(8.36f, 19.12f)
                curveToRelative(0.53f, 0.08f, 1.08f, 0.13f, 1.64f, 0.13f)
                horizontalLineToRelative(9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(12f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -4f, -16f)
                horizontalLineTo(5.39f)
                arcToRelative(10f, 10f, 0f, false, false, 4.98f, 17.37f)
                close()
                moveTo(12f, 8f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _RemixAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _RemixAdd24: ImageVector? = null
