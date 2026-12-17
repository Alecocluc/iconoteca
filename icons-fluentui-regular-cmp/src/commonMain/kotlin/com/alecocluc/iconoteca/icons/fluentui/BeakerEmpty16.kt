package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BeakerEmpty16: ImageVector
    get() {
        if (_BeakerEmpty16 != null) {
            return _BeakerEmpty16!!
        }
        _BeakerEmpty16 = ImageVector.Builder(
            name = "BeakerEmpty16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.56f, 11.74f)
                lineTo(10.95f, 9f)
                lineToRelative(-0.61f, -1.05f)
                arcTo(2.53f, 2.53f, 0f, false, true, 10f, 6.69f)
                verticalLineTo(3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(3.69f)
                curveToRelative(0f, 0.44f, -0.12f, 0.88f, -0.34f, 1.26f)
                lineTo(5.05f, 9f)
                lineToRelative(-1.61f, 2.74f)
                arcTo(1.5f, 1.5f, 0f, false, false, 4.74f, 14f)
                horizontalLineToRelative(6.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.3f, -2.26f)
                close()
                moveTo(11.26f, 13f)
                horizontalLineTo(4.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.75f)
                lineTo(5.62f, 10f)
                lineToRelative(0.58f, -1f)
                lineToRelative(0.32f, -0.55f)
                arcTo(3.4f, 3.4f, 0f, false, false, 7f, 6.69f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3.69f)
                curveToRelative(0f, 0.62f, 0.16f, 1.23f, 0.48f, 1.76f)
                lineTo(9.8f, 9f)
                lineToRelative(0.58f, 1f)
                lineToRelative(1.31f, 2.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, 0.75f)
                close()
            }
        }.build()
        return _BeakerEmpty16!!
    }

@Suppress("ObjectPropertyName")
private var _BeakerEmpty16: ImageVector? = null
