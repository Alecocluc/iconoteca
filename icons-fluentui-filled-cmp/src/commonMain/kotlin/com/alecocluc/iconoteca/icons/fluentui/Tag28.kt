package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Tag28: ImageVector
    get() {
        if (_Tag28 != null) {
            return _Tag28!!
        }
        _Tag28 = ImageVector.Builder(
            name = "Tag28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.99f, 3.95f)
                curveToRelative(0.6f, -0.6f, 1.43f, -0.95f, 2.3f, -0.95f)
                horizontalLineToRelative(6.96f)
                arcTo(2.75f, 2.75f, 0f, false, true, 25f, 5.75f)
                verticalLineToRelative(6.96f)
                curveToRelative(0f, 0.87f, -0.34f, 1.7f, -0.95f, 2.3f)
                lineToRelative(-9.25f, 9.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineTo(3.74f, 17.8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineToRelative(9.25f, -9.25f)
                close()
                moveTo(19.5f, 10f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _Tag28!!
    }

@Suppress("ObjectPropertyName")
private var _Tag28: ImageVector? = null
