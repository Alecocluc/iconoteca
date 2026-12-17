package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Braces20: ImageVector
    get() {
        if (_Braces20 != null) {
            return _Braces20!!
        }
        _Braces20 = ImageVector.Builder(
            name = "Braces20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6.23f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                curveTo(5.55f, 4.5f, 5f, 5.06f, 5f, 5.75f)
                lineTo(5f, 8.38f)
                curveToRelative(0f, 0.6f, -0.21f, 1.17f, -0.58f, 1.62f)
                curveToRelative(0.37f, 0.45f, 0.58f, 1.02f, 0.58f, 1.62f)
                verticalLineToRelative(2.63f)
                curveToRelative(0f, 0.7f, 0.56f, 1.25f, 1.25f, 1.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, -2.75f)
                verticalLineToRelative(-2.63f)
                curveToRelative(0f, -0.4f, -0.22f, -0.76f, -0.57f, -0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.36f)
                curveToRelative(0.35f, -0.18f, 0.57f, -0.54f, 0.57f, -0.94f)
                verticalLineTo(5.75f)
                close()
                moveToRelative(13f, 0f)
                arcTo(2.75f, 2.75f, 0f, false, false, 13.77f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                lineTo(15f, 8.38f)
                curveToRelative(0f, 0.6f, 0.21f, 1.17f, 0.58f, 1.62f)
                arcToRelative(2.56f, 2.56f, 0f, false, false, -0.58f, 1.62f)
                verticalLineToRelative(2.63f)
                curveToRelative(0f, 0.7f, -0.56f, 1.25f, -1.25f, 1.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineToRelative(-2.63f)
                curveToRelative(0f, -0.4f, 0.22f, -0.76f, 0.57f, -0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.36f)
                arcToRelative(1.06f, 1.06f, 0f, false, true, -0.57f, -0.94f)
                verticalLineTo(5.75f)
                close()
            }
        }.build()
        return _Braces20!!
    }

@Suppress("ObjectPropertyName")
private var _Braces20: ImageVector? = null
