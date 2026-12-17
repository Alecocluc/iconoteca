package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Ram20: ImageVector
    get() {
        if (_Ram20 != null) {
            return _Ram20!!
        }
        _Ram20 = ImageVector.Builder(
            name = "Ram20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 7f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                close()
                moveToRelative(6.5f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(1f, 3f)
                horizontalLineTo(15f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(3.54f, -6f)
                curveToRelative(0.26f, 0f, 0.5f, 0.05f, 0.74f, 0.16f)
                arcTo(2.06f, 2.06f, 0f, false, true, 18f, 5.96f)
                verticalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, true, -1f, 1.73f)
                verticalLineToRelative(1.77f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -0.44f, 1.05f)
                curveToRelative(-0.13f, 0.14f, -0.3f, 0.25f, -0.48f, 0.33f)
                curveToRelative(-0.19f, 0.09f, -0.38f, 0.13f, -0.58f, 0.12f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.48f, 0.48f, 0f, false, true, -0.35f, -0.15f)
                lineTo(10f, 14.7f)
                lineToRelative(-1.15f, 1.15f)
                curveToRelative(-0.1f, 0.1f, -0.21f, 0.15f, -0.35f, 0.15f)
                horizontalLineToRelative(-4f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -1.05f, -0.44f)
                curveToRelative(-0.14f, -0.13f, -0.25f, -0.3f, -0.33f, -0.48f)
                arcTo(1.32f, 1.32f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-1.77f)
                curveToRelative(-0.3f, -0.17f, -0.55f, -0.42f, -0.73f, -0.73f)
                arcTo(2.06f, 2.06f, 0f, false, true, 2f, 11f)
                verticalLineTo(5.96f)
                curveToRelative(0f, -0.26f, 0.05f, -0.5f, 0.16f, -0.74f)
                arcTo(2.06f, 2.06f, 0f, false, true, 3.96f, 4f)
                horizontalLineToRelative(12.08f)
                close()
                moveToRelative(-0.66f, 2.08f)
                arcTo(0.95f, 0.95f, 0f, false, false, 15f, 6f)
                horizontalLineTo(5f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, -0.4f, 0.08f)
                curveToRelative(-0.12f, 0.06f, -0.22f, 0.13f, -0.31f, 0.22f)
                arcTo(1f, 1f, 0f, false, false, 4f, 7f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.15f, 0.03f, 0.28f, 0.08f, 0.4f)
                curveToRelative(0.04f, 0.12f, 0.12f, 0.22f, 0.2f, 0.31f)
                curveToRelative(0.1f, 0.09f, 0.21f, 0.16f, 0.33f, 0.21f)
                curveToRelative(0.12f, 0.05f, 0.25f, 0.08f, 0.39f, 0.08f)
                horizontalLineToRelative(10f)
                curveToRelative(0.14f, 0f, 0.27f, -0.02f, 0.4f, -0.08f)
                curveToRelative(0.12f, -0.06f, 0.22f, -0.13f, 0.31f, -0.22f)
                arcTo(1f, 1f, 0f, false, false, 16f, 10f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -0.3f, -0.71f)
                arcToRelative(1.1f, 1.1f, 0f, false, false, -0.32f, -0.21f)
                close()
            }
        }.build()
        return _Ram20!!
    }

@Suppress("ObjectPropertyName")
private var _Ram20: ImageVector? = null
