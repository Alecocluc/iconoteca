package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudOff16: ImageVector
    get() {
        if (_CloudOff16 != null) {
            return _CloudOff16!!
        }
        _CloudOff16 = ImageVector.Builder(
            name = "CloudOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.25f, 12.96f)
                lineToRelative(1.9f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.71f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(3.3f, 3.3f)
                curveToRelative(-0.22f, 0.42f, -0.36f, 0.88f, -0.42f, 1.36f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.25f, 13f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.17f, 0f, 0.34f, -0.01f, 0.5f, -0.04f)
                close()
                moveTo(11.3f, 12f)
                horizontalLineTo(4.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                horizontalLineToRelative(0.25f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 0.2f, -1.09f)
                lineTo(11.3f, 12f)
                close()
                moveTo(14f, 9.75f)
                curveToRelative(0f, 0.6f, -0.23f, 1.13f, -0.6f, 1.53f)
                lineToRelative(0.7f, 0.7f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, -2.13f, -5.47f)
                arcToRelative(4f, 4f, 0f, false, false, -6.18f, -2.84f)
                lineToRelative(0.72f, 0.72f)
                arcTo(3f, 3f, 0f, false, true, 11f, 7f)
                curveToRelative(0f, 0.29f, 0.22f, 0.51f, 0.5f, 0.51f)
                horizontalLineToRelative(0.25f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                close()
            }
        }.build()
        return _CloudOff16!!
    }

@Suppress("ObjectPropertyName")
private var _CloudOff16: ImageVector? = null
