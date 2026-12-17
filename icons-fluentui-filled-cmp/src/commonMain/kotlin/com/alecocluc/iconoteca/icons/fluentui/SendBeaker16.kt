package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SendBeaker16: ImageVector
    get() {
        if (_SendBeaker16 != null) {
            return _SendBeaker16!!
        }
        _SendBeaker16 = ImageVector.Builder(
            name = "SendBeaker16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.72f, 0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, 0.55f)
                lineToRelative(1.4f, 4.85f)
                curveToRelative(0.06f, 0.18f, 0.21f, 0.32f, 0.4f, 0.35f)
                lineToRelative(5.69f, 0.95f)
                curveToRelative(0.27f, 0.06f, 0.27f, 0.44f, 0f, 0.5f)
                lineToRelative(-5.69f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.35f)
                lineToRelative(-1.4f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, 0.55f)
                lineTo(10f, 10.3f)
                verticalLineToRelative(-1.4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10.5f, 6f)
                horizontalLineToRelative(2.12f)
                lineTo(1.72f, 0.55f)
                close()
                moveTo(14f, 10.4f)
                arcToRelative(2f, 2f, 0f, false, false, 0.22f, 0.92f)
                lineToRelative(0.35f, 0.68f)
                horizontalLineToRelative(-4.14f)
                lineToRelative(0.35f, -0.67f)
                arcToRelative(2f, 2f, 0f, false, false, 0.22f, -0.92f)
                verticalLineTo(8f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(2.4f)
                close()
                moveTo(9.9f, 13f)
                lineToRelative(-0.8f, 1.54f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, 1.46f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, 0.89f, -1.46f)
                lineToRelative(-0.8f, -1.54f)
                horizontalLineTo(9.9f)
                close()
            }
        }.build()
        return _SendBeaker16!!
    }

@Suppress("ObjectPropertyName")
private var _SendBeaker16: ImageVector? = null
