package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Couch48: ImageVector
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
                moveTo(13.25f, 11f)
                arcTo(5.25f, 5.25f, 0f, false, false, 8f, 16.25f)
                verticalLineToRelative(1.46f)
                arcTo(5.5f, 5.5f, 0f, false, false, 4f, 23f)
                verticalLineToRelative(6.75f)
                curveToRelative(0f, 2.47f, 1.7f, 4.54f, 4f, 5.1f)
                verticalLineToRelative(2.9f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(35f)
                horizontalLineToRelative(27f)
                verticalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-2.9f)
                curveToRelative(2.3f, -0.56f, 4f, -2.63f, 4f, -5.1f)
                verticalLineTo(23f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4f, -5.3f)
                verticalLineToRelative(-1.45f)
                curveToRelative(0f, -2.9f, -2.35f, -5.25f, -5.25f, -5.25f)
                horizontalLineToRelative(-21.5f)
                close()
                moveToRelative(24.25f, 6.6f)
                arcTo(5.5f, 5.5f, 0f, false, false, 33f, 23f)
                horizontalLineTo(15f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.5f, -5.4f)
                verticalLineToRelative(-1.35f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, -2.75f)
                horizontalLineToRelative(21.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineToRelative(1.34f)
                close()
                moveTo(6.5f, 23f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(20.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(23f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                verticalLineToRelative(6.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, 2.75f)
                horizontalLineTo(9.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, -2.75f)
                verticalLineTo(23f)
                close()
            }
        }.build()
        return _Couch48!!
    }

@Suppress("ObjectPropertyName")
private var _Couch48: ImageVector? = null
