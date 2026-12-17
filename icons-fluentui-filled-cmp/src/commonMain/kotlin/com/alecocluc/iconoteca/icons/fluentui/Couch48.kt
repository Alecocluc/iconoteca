package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Couch48: ImageVector
    get() {
        if (_Couch48 != null) {
            return _Couch48!!
        }
        _Couch48 = ImageVector.Builder(
            name = "Couch48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(34.75f, 11f)
                horizontalLineToRelative(-21.5f)
                arcTo(5.25f, 5.25f, 0f, false, false, 8f, 16.25f)
                verticalLineToRelative(0.77f)
                lineToRelative(0.5f, -0.02f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 6.48f, 6f)
                horizontalLineToRelative(18.04f)
                arcTo(6.5f, 6.5f, 0f, false, true, 40f, 17.02f)
                verticalLineToRelative(-0.77f)
                curveToRelative(0f, -2.9f, -2.35f, -5.25f, -5.25f, -5.25f)
                close()
                moveToRelative(4.75f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(6.25f)
                curveToRelative(0f, 2.47f, -1.7f, 4.54f, -4f, 5.1f)
                verticalLineToRelative(2.9f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(35f)
                horizontalLineToRelative(-27f)
                verticalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-2.9f)
                curveToRelative(-2.3f, -0.56f, -4f, -2.63f, -4f, -5.1f)
                verticalLineTo(23.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(20f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-0.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, -4.5f)
                close()
            }
        }.build()
        return _Couch48!!
    }

@Suppress("ObjectPropertyName")
private var _Couch48: ImageVector? = null
