package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Clover48: ImageVector
    get() {
        if (_Clover48 != null) {
            return _Clover48!!
        }
        _Clover48 = ImageVector.Builder(
            name = "Clover48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 4f)
                arcToRelative(9.5f, 9.5f, 0f, true, false, 0f, 19f)
                horizontalLineToRelative(8.25f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(13.5f)
                arcTo(9.5f, 9.5f, 0f, false, false, 13.5f, 4f)
                close()
                moveToRelative(-7f, 9.5f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-7f)
                arcToRelative(7f, 7f, 0f, false, true, -7f, -7f)
                close()
                moveTo(13.47f, 44f)
                arcToRelative(9.45f, 9.45f, 0f, true, true, -0.02f, -18.9f)
                horizontalLineToRelative(8.3f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(8.15f)
                curveToRelative(0f, 5.25f, -4.28f, 9.5f, -9.53f, 9.5f)
                close()
                moveTo(6.5f, 34.55f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, 6.97f, 6.95f)
                arcToRelative(7.02f, 7.02f, 0f, false, false, 7.03f, -7f)
                verticalLineToRelative(-6.9f)
                horizontalLineToRelative(-7.05f)
                arcToRelative(6.95f, 6.95f, 0f, false, false, -6.95f, 6.95f)
                close()
                moveTo(44f, 13.5f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, -19f, 0f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(8.25f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, 9.5f, -9.5f)
                close()
                moveToRelative(-9.5f, -7f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-7f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, -7f)
                close()
                moveToRelative(0f, 37.5f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, 0f, -19f)
                horizontalLineToRelative(-8.25f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(8.25f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, 9.5f, 9.5f)
                close()
                moveToRelative(7f, -9.5f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(7f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 7f)
                close()
            }
        }.build()
        return _Clover48!!
    }

@Suppress("ObjectPropertyName")
private var _Clover48: ImageVector? = null
