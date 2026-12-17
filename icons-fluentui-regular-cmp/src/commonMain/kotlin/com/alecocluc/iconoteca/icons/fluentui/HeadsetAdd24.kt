package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeadsetAdd24: ImageVector
    get() {
        if (_HeadsetAdd24 != null) {
            return _HeadsetAdd24!!
        }
        _HeadsetAdd24 = ImageVector.Builder(
            name = "HeadsetAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(18f, 7f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
                moveToRelative(-0.5f, 6f)
                curveToRelative(0.52f, 0f, 1.02f, -0.06f, 1.5f, -0.17f)
                verticalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, -1.85f, 2f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineToRelative(-4.14f)
                curveToRelative(0.46f, 0.3f, 0.97f, 0.53f, 1.5f, 0.7f)
                verticalLineToRelative(2.82f)
                horizontalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.41f)
                verticalLineTo(13f)
                close()
                moveTo(12.02f, 3f)
                curveToRelative(-0.3f, 0.48f, -0.55f, 1f, -0.72f, 1.54f)
                arcTo(5.5f, 5.5f, 0f, false, false, 6.5f, 10f)
                verticalLineToRelative(1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 1.2f, 0.93f, 2.17f, 2.1f, 2.24f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(1.13f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 0f, 1.5f)
                horizontalLineTo(8.75f)
                curveToRelative(-2f, 0f, -3.64f, -1.57f, -3.74f, -3.55f)
                lineToRelative(-0.01f, -0.2f)
                verticalLineTo(10f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, -7f)
                horizontalLineToRelative(0.02f)
                close()
                moveTo(12f, 19.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-3.5f, -7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _HeadsetAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _HeadsetAdd24: ImageVector? = null
