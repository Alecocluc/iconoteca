package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeadsetVr24: ImageVector
    get() {
        if (_HeadsetVr24 != null) {
            return _HeadsetVr24!!
        }
        _HeadsetVr24 = ImageVector.Builder(
            name = "HeadsetVr24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-6.25f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(7.25f, 0.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(9.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(5f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(2f)
                verticalLineToRelative(2.5f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(1.55f)
                arcToRelative(4f, 4f, 0f, false, false, 2.16f, -0.64f)
                lineToRelative(2.15f, -1.38f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0.28f, 0f)
                lineToRelative(2.15f, 1.38f)
                arcToRelative(4f, 4f, 0f, false, false, 2.16f, 0.64f)
                horizontalLineTo(18f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(14f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(22f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(6f, 6.5f)
                horizontalLineToRelative(12f)
                arcTo(2.5f, 2.5f, 0f, false, true, 20.5f, 9f)
                verticalLineToRelative(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 19f)
                horizontalLineToRelative(-1.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.35f, -0.4f)
                lineToRelative(-2.15f, -1.38f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.9f, 0f)
                lineTo(8.9f, 18.6f)
                curveToRelative(-0.4f, 0.26f, -0.88f, 0.4f, -1.35f, 0.4f)
                horizontalLineTo(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineTo(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6f, 6.5f)
                close()
            }
        }.build()
        return _HeadsetVr24!!
    }

@Suppress("ObjectPropertyName")
private var _HeadsetVr24: ImageVector? = null
