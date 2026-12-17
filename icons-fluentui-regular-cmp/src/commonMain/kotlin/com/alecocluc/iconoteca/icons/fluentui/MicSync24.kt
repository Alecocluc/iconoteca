package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicSync24: ImageVector
    get() {
        if (_MicSync24 != null) {
            return _MicSync24!!
        }
        _MicSync24 = ImageVector.Builder(
            name = "MicSync24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(4.75f, 11f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(0.5f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 5.03f, 5.25f)
                horizontalLineTo(11f)
                curveToRelative(0f, 1.1f, 0.27f, 2.13f, 0.75f, 3.03f)
                verticalLineToRelative(0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-2.37f)
                arcTo(6.75f, 6.75f, 0f, false, true, 4f, 12.48f)
                verticalLineToRelative(-0.73f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(9.75f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.55f)
                arcToRelative(3.49f, 3.49f, 0f, false, false, 5.17f, -0.2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.76f, -0.64f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15.5f, 19f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.55f)
                arcToRelative(3.49f, 3.49f, 0f, false, false, -5.34f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.81f, 0.59f)
                arcTo(2.5f, 2.5f, 0f, false, true, 19.5f, 16f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(11f, 2f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(5.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -1.54f, 0.9f)
                curveToRelative(0.03f, -0.13f, 0.04f, -0.26f, 0.04f, -0.4f)
                verticalLineTo(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.3f, 2.36f)
                curveToRelative(-0.27f, 0.51f, -0.49f, 1.06f, -0.62f, 1.64f)
                arcTo(4f, 4f, 0f, false, true, 7f, 12f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                close()
            }
        }.build()
        return _MicSync24!!
    }

@Suppress("ObjectPropertyName")
private var _MicSync24: ImageVector? = null
