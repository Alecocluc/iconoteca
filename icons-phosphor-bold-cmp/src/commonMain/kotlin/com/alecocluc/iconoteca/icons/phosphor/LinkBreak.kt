package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LinkBreak: ImageVector
    get() {
        if (_LinkBreak != null) {
            return _LinkBreak!!
        }
        _LinkBreak = ImageVector.Builder(
            name = "LinkBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148.48f, 67.93f)
                lineToRelative(-3.41f, 3.93f)
                arcToRelative(12f, 12f, 0f, true, true, -18.14f, -15.72f)
                lineToRelative(3.72f, -4.29f)
                curveToRelative(0.19f, -0.21f, 0.38f, -0.42f, 0.58f, -0.62f)
                arcToRelative(52f, 52f, 0f, false, true, 73.54f, 73.54f)
                curveToRelative(-0.2f, 0.2f, -0.41f, 0.39f, -0.62f, 0.58f)
                lineToRelative(-4.29f, 3.72f)
                arcToRelative(12f, 12f, 0f, true, true, -15.72f, -18.14f)
                lineToRelative(3.93f, -3.41f)
                arcToRelative(28f, 28f, 0f, false, false, -39.59f, -39.59f)
                close()
                moveToRelative(-20.62f, 115f)
                arcToRelative(12f, 12f, 0f, false, false, -16.93f, 1.21f)
                lineToRelative(-3.41f, 3.93f)
                arcToRelative(28f, 28f, 0f, false, true, -39.59f, -39.59f)
                lineToRelative(3.93f, -3.41f)
                arcToRelative(12f, 12f, 0f, false, false, -15.72f, -18.14f)
                lineToRelative(-4.29f, 3.72f)
                curveToRelative(-0.21f, 0.19f, -0.42f, 0.38f, -0.62f, 0.58f)
                arcToRelative(52f, 52f, 0f, false, false, 73.54f, 73.54f)
                curveToRelative(0.2f, -0.2f, 0.39f, -0.41f, 0.58f, -0.62f)
                lineToRelative(3.72f, -4.29f)
                arcTo(12f, 12f, 0f, false, false, 127.86f, 182.93f)
                close()
                moveTo(208f, 148f)
                horizontalLineTo(188f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(48f, 108f)
                horizontalLineTo(68f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(112f, 68f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(188f)
                arcTo(12f, 12f, 0f, false, false, 160f, 176f)
                close()
                moveTo(96f, 80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(68f)
                arcTo(12f, 12f, 0f, false, false, 96f, 80f)
                close()
            }
        }.build()
        return _LinkBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkBreak: ImageVector? = null
