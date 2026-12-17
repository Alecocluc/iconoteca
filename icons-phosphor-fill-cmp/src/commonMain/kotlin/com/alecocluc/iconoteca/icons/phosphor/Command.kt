package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Command: ImageVector
    get() {
        if (_Command != null) {
            return _Command!!
        }
        _Command = ImageVector.Builder(
            name = "Command",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 86.38f)
                verticalLineTo(100f)
                horizontalLineTo(86.38f)
                arcTo(14.25f, 14.25f, 0f, false, true, 72f, 87f)
                arcTo(14f, 14f, 0f, false, true, 87f, 72f)
                arcTo(14.25f, 14.25f, 0f, false, true, 100f, 86.38f)
                close()
                moveTo(72f, 169f)
                arcToRelative(14f, 14f, 0f, false, false, 15f, 15f)
                arcToRelative(14.25f, 14.25f, 0f, false, false, 13f, -14.34f)
                verticalLineTo(156f)
                horizontalLineTo(86.38f)
                arcTo(14.25f, 14.25f, 0f, false, false, 72f, 169f)
                close()
                moveTo(184f, 87f)
                arcToRelative(14f, 14f, 0f, false, false, -15f, -15f)
                arcToRelative(14.25f, 14.25f, 0f, false, false, -13f, 14.34f)
                verticalLineTo(100f)
                horizontalLineToRelative(13.62f)
                arcTo(14.25f, 14.25f, 0f, false, false, 184f, 87f)
                close()
                moveToRelative(40f, -23f)
                verticalLineTo(192f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                horizontalLineTo(64f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineTo(64f)
                arcTo(32f, 32f, 0f, false, true, 64f, 32f)
                horizontalLineTo(192f)
                arcTo(32f, 32f, 0f, false, true, 224f, 64f)
                close()
                moveToRelative(-68f, 76f)
                verticalLineTo(116f)
                horizontalLineToRelative(13.38f)
                curveToRelative(16.39f, 0f, 30.21f, -12.88f, 30.61f, -29.25f)
                arcTo(30f, 30f, 0f, false, false, 169.25f, 56f)
                curveTo(152.88f, 56.41f, 140f, 70.23f, 140f, 86.62f)
                verticalLineTo(100f)
                horizontalLineTo(116f)
                verticalLineTo(86.62f)
                curveTo(116f, 70.23f, 103.12f, 56.41f, 86.75f, 56f)
                arcTo(30f, 30f, 0f, false, false, 56f, 86.75f)
                curveTo(56.41f, 103.12f, 70.23f, 116f, 86.62f, 116f)
                horizontalLineTo(100f)
                verticalLineToRelative(24f)
                horizontalLineTo(86.62f)
                curveTo(70.23f, 140f, 56.41f, 152.88f, 56f, 169.25f)
                arcTo(30f, 30f, 0f, false, false, 86.75f, 200f)
                curveToRelative(16.37f, -0.4f, 29.25f, -14.22f, 29.25f, -30.61f)
                verticalLineTo(156f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(13.38f)
                curveToRelative(0f, 16.39f, 12.88f, 30.21f, 29.25f, 30.61f)
                arcTo(30f, 30f, 0f, false, false, 200f, 169.25f)
                curveToRelative(-0.4f, -16.37f, -14.22f, -29.25f, -30.61f, -29.25f)
                close()
                moveToRelative(-40f, 0f)
                horizontalLineToRelative(24f)
                verticalLineTo(116f)
                horizontalLineTo(116f)
                close()
                moveToRelative(40f, 30f)
                arcToRelative(14f, 14f, 0f, true, false, 14f, -14f)
                horizontalLineTo(156f)
                close()
            }
        }.build()
        return _Command!!
    }

@Suppress("ObjectPropertyName")
private var _Command: ImageVector? = null
