package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ProhibitedMultiple24: ImageVector
    get() {
        if (_ProhibitedMultiple24 != null) {
            return _ProhibitedMultiple24!!
        }
        _ProhibitedMultiple24 = ImageVector.Builder(
            name = "ProhibitedMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.7f, 5.7f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 10.05f, -0.5f)
                lineTo(5.19f, 15.74f)
                arcTo(7.5f, 7.5f, 0f, false, true, 5.7f, 5.7f)
                close()
                moveToRelative(0.55f, 11.1f)
                lineTo(16.81f, 6.26f)
                arcTo(7.5f, 7.5f, 0f, false, true, 6.25f, 16.81f)
                close()
                moveTo(17.36f, 4.65f)
                arcTo(9f, 9f, 0f, true, false, 4.64f, 17.36f)
                arcTo(9f, 9f, 0f, false, false, 17.36f, 4.64f)
                close()
                moveTo(21f, 11f)
                arcToRelative(10f, 10f, 0f, false, true, -12.5f, 9.68f)
                arcTo(9f, 9f, 0f, false, false, 20.69f, 8.5f)
                curveToRelative(0.2f, 0.8f, 0.31f, 1.65f, 0.31f, 2.51f)
                close()
            }
        }.build()
        return _ProhibitedMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitedMultiple24: ImageVector? = null
