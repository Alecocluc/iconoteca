package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayerDiagonalPerson20: ImageVector
    get() {
        if (_LayerDiagonalPerson20 != null) {
            return _LayerDiagonalPerson20!!
        }
        _LayerDiagonalPerson20 = ImageVector.Builder(
            name = "LayerDiagonalPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 3.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.05f, -1.3f)
                lineTo(3.58f, 4.44f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.76f)
                verticalLineToRelative(5.74f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2f, 1.41f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.93f, 0.56f, -1.76f, 1.42f, -2.1f)
                lineToRelative(6.08f, -2.4f)
                close()
                moveToRelative(3f, 2.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.05f, -1.4f)
                lineTo(6.26f, 6.57f)
                arcTo(2f, 2f, 0f, false, false, 5f, 8.42f)
                verticalLineToRelative(6.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.05f, 1.4f)
                lineToRelative(0.95f, -0.38f)
                verticalLineTo(9.54f)
                arcToRelative(2f, 2f, 0f, false, true, 1.26f, -1.86f)
                lineTo(14.5f, 5.6f)
                verticalLineToRelative(-0.1f)
                close()
                moveToRelative(1.45f, 0.6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 18f, 7.5f)
                verticalLineToRelative(2.84f)
                arcToRelative(3f, 3f, 0f, true, false, -4.73f, 3.67f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11f, 16.5f)
                curveToRelative(0f, 0.44f, 0.09f, 0.89f, 0.27f, 1.3f)
                lineToRelative(-0.22f, 0.1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 16.5f)
                verticalLineTo(9.88f)
                curveToRelative(0f, -0.62f, 0.38f, -1.17f, 0.95f, -1.4f)
                lineToRelative(6f, -2.37f)
                close()
                moveTo(17.5f, 12f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(12f, 17.75f, 12f, 16.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _LayerDiagonalPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _LayerDiagonalPerson20: ImageVector? = null
