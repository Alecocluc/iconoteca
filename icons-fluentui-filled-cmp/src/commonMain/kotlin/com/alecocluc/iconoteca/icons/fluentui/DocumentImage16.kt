package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentImage16: ImageVector
    get() {
        if (_DocumentImage16 != null) {
            return _DocumentImage16!!
        }
        _DocumentImage16 = ImageVector.Builder(
            name = "DocumentImage16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 1f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1.84f)
                curveToRelative(0.22f, -0.45f, 0.34f, -0.96f, 0.34f, -1.5f)
                verticalLineToRelative(-4f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 6f)
                horizontalLineTo(4f)
                verticalLineTo(2.5f)
                curveTo(4f, 1.67f, 4.67f, 1f, 5.5f, 1f)
                horizontalLineTo(9f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.25f)
                lineTo(10f, 1.25f)
                close()
                moveTo(1f, 9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 7f)
                horizontalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 9.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.5f, -0.15f, 0.98f, -0.41f, 1.38f)
                lineToRelative(-3.03f, -3.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineTo(1.4f, 14.88f)
                curveTo(1.15f, 14.48f, 1f, 14f, 1f, 13.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(7f, 0.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveToRelative(-5.88f, 5.84f)
                curveToRelative(0.4f, 0.26f, 0.87f, 0.41f, 1.38f, 0.41f)
                horizontalLineToRelative(4f)
                curveToRelative(0.51f, 0f, 0.98f, -0.15f, 1.38f, -0.41f)
                lineToRelative(-3.03f, -3.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(2.12f, 15.6f)
                close()
            }
        }.build()
        return _DocumentImage16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentImage16: ImageVector? = null
