package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatArrowBackDown28: ImageVector
    get() {
        if (_ChatArrowBackDown28 != null) {
            return _ChatArrowBackDown28!!
        }
        _ChatArrowBackDown28 = ImageVector.Builder(
            name = "ChatArrowBackDown28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3.5f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, -9.14f, 15.68f)
                curveToRelative(0.1f, 0.17f, 0.13f, 0.38f, 0.07f, 0.57f)
                lineTo(3.61f, 24.4f)
                lineToRelative(4.64f, -1.32f)
                curveToRelative(0.2f, -0.06f, 0.4f, -0.03f, 0.57f, 0.07f)
                arcToRelative(10.45f, 10.45f, 0f, false, false, 5.33f, 1.36f)
                curveToRelative(0.33f, 0.52f, 0.73f, 1f, 1.17f, 1.43f)
                arcToRelative(12.14f, 12.14f, 0f, false, true, -6.96f, -1.33f)
                lineTo(3.6f, 25.95f)
                curveToRelative(-0.94f, 0.27f, -1.8f, -0.6f, -1.54f, -1.54f)
                lineToRelative(1.36f, -4.77f)
                arcToRelative(12f, 12f, 0f, true, true, 22.52f, -4.32f)
                curveToRelative(-0.43f, -0.44f, -0.9f, -0.84f, -1.43f, -1.17f)
                verticalLineTo(14f)
                curveToRelative(0f, -5.8f, -4.7f, -10.5f, -10.5f, -10.5f)
                close()
                moveToRelative(13f, 17f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 13f, 0f)
                close()
                moveToRelative(-8.15f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(17.71f, 21f)
                horizontalLineToRelative(2.54f)
                arcTo(2.75f, 2.75f, 0f, false, false, 23f, 18.25f)
                verticalLineTo(18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(0.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 20.25f, 22f)
                horizontalLineToRelative(-2.54f)
                lineToRelative(1.14f, 1.15f)
                close()
            }
        }.build()
        return _ChatArrowBackDown28!!
    }

@Suppress("ObjectPropertyName")
private var _ChatArrowBackDown28: ImageVector? = null
