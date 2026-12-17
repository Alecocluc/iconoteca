package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonBoardAdd16: ImageVector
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
                moveTo(3.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 3.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 11f)
                horizontalLineToRelative(2.52f)
                curveToRelative(0.05f, -0.58f, 0.2f, -1.13f, 0.41f, -1.64f)
                lineTo(6f, 9.38f)
                curveToRelative(-1.06f, 0f, -1.78f, -0.25f, -2.24f, -0.62f)
                arcToRelative(1.63f, 1.63f, 0f, false, true, -0.63f, -1.26f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.62f, 0.5f, -1.13f, 1.12f, -1.13f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.44f, 0f, 0.81f, 0.25f, 1f, 0.62f)
                arcTo(5.47f, 5.47f, 0f, false, true, 11f, 6.02f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(0f, 11f)
                horizontalLineToRelative(2.52f)
                curveToRelative(0.03f, 0.34f, 0.1f, 0.68f, 0.19f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                close()
                moveTo(13f, 5.5f)
                verticalLineToRelative(0.7f)
                curveToRelative(-0.32f, -0.08f, -0.66f, -0.15f, -1f, -0.18f)
                verticalLineTo(3.5f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                close()
                moveToRelative(-7f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(10f, 6f)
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
