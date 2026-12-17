package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonBoardAdd16: ImageVector
    get() {
        if (_PersonBoardAdd16 != null) {
            return _PersonBoardAdd16!!
        }
        _PersonBoardAdd16 = ImageVector.Builder(
            name = "PersonBoardAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(3f, 7.25f)
                curveTo(3f, 6.56f, 3.56f, 6f, 4.25f, 6f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.48f, 0f, 0.9f, 0.27f, 1.11f, 0.67f)
                curveToRelative(-0.3f, 0.17f, -0.6f, 0.37f, -0.86f, 0.59f)
                verticalLineToRelative(-0.01f)
                arcTo(0.25f, 0.25f, 0f, false, false, 7.75f, 7f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 0.14f, 0.06f, 0.37f, 0.31f, 0.58f)
                curveToRelative(0.26f, 0.2f, 0.76f, 0.42f, 1.69f, 0.42f)
                curveToRelative(0.39f, 0f, 0.7f, -0.04f, 0.95f, -0.1f)
                curveToRelative(-0.23f, 0.34f, -0.42f, 0.7f, -0.57f, 1.09f)
                lineTo(6f, 9.5f)
                curveToRelative(-1.08f, 0f, -1.83f, -0.25f, -2.32f, -0.65f)
                curveToRelative(-0.5f, -0.4f, -0.68f, -0.92f, -0.68f, -1.35f)
                verticalLineToRelative(-0.25f)
                close()
                moveToRelative(7f, -3.75f)
                verticalLineToRelative(2.7f)
                curveToRelative(0.32f, -0.08f, 0.66f, -0.15f, 1f, -0.18f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 1f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 3.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 11f)
                horizontalLineToRelative(2.52f)
                curveToRelative(0.03f, -0.34f, 0.1f, -0.68f, 0.19f, -1f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 8.5f)
                verticalLineToRelative(-5f)
                curveTo(2f, 2.67f, 2.67f, 2f, 3.5f, 2f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
                moveTo(3.5f, 12f)
                horizontalLineToRelative(2.52f)
                curveToRelative(0.03f, 0.34f, 0.1f, 0.68f, 0.19f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                close()
                moveTo(12f, 6.02f)
                curveToRelative(0.34f, 0.03f, 0.68f, 0.1f, 1f, 0.19f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                verticalLineToRelative(2.52f)
                close()
                moveToRelative(4f, 5.48f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(9.5f)
                close()
            }
        }.build()
        return _PersonBoardAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoardAdd16: ImageVector? = null
