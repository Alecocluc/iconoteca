package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonBoardAdd32: ImageVector
    get() {
        if (_PersonBoardAdd32 != null) {
            return _PersonBoardAdd32!!
        }
        _PersonBoardAdd32 = ImageVector.Builder(
            name = "PersonBoardAdd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 25f)
                horizontalLineToRelative(6.72f)
                arcToRelative(9.03f, 9.03f, 0f, false, true, -0.1f, -3.5f)
                horizontalLineTo(14f)
                curveToRelative(-1.62f, 0f, -3.19f, -0.3f, -4.38f, -0.98f)
                arcToRelative(3.84f, 3.84f, 0f, false, true, -2.12f, -3.4f)
                curveToRelative(0f, -1.17f, 0.95f, -2.12f, 2.13f, -2.12f)
                horizontalLineToRelative(8.74f)
                curveToRelative(0.15f, 0f, 0.29f, 0.01f, 0.42f, 0.04f)
                arcToRelative(8.96f, 8.96f, 0f, false, true, 6.21f, -0.82f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 20.5f, 3f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(0f, 23.5f)
                horizontalLineToRelative(7.2f)
                arcToRelative(9f, 9f, 0f, false, false, 1.18f, 2f)
                horizontalLineTo(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.75f, -2f)
                horizontalLineToRelative(0.25f)
                close()
                moveToRelative(21f, -15.5f)
                verticalLineToRelative(4.88f)
                arcToRelative(9f, 9f, 0f, false, false, -2f, -1.17f)
                verticalLineTo(7.25f)
                curveToRelative(1.2f, 0.81f, 2f, 2.19f, 2f, 3.75f)
                close()
                moveToRelative(-18f, -1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(12.5f, 21f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(1f, -12.25f)
                verticalLineTo(22f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(23.5f)
                horizontalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.75f)
                verticalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _PersonBoardAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoardAdd32: ImageVector? = null
