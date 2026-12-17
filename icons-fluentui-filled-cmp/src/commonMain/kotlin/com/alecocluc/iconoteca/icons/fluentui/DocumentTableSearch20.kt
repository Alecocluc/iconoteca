package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentTableSearch20: ImageVector
    get() {
        if (_DocumentTableSearch20 != null) {
            return _DocumentTableSearch20!!
        }
        _DocumentTableSearch20 = ImageVector.Builder(
            name = "DocumentTableSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 15f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(13f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0.12f, 1f)
                lineToRelative(1.44f, 1.44f)
                curveToRelative(0.16f, 0.16f, 0.28f, 0.36f, 0.35f, 0.56f)
                horizontalLineToRelative(3.59f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 6.5f)
                verticalLineTo(2f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(5.53f)
                arcToRelative(4.55f, 4.55f, 0f, false, true, 2.44f, 0.4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.5f, 9f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(9.12f)
                close()
                moveTo(13f, 12f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-2f, -9.75f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                lineTo(11f, 2.25f)
                close()
                moveTo(7.3f, 15.6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(7.3f, 15.6f)
                close()
                moveTo(7f, 13.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
            }
        }.build()
        return _DocumentTableSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTableSearch20: ImageVector? = null
