package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudOff28: ImageVector
    get() {
        if (_CloudOff28 != null) {
            return _CloudOff28!!
        }
        _CloudOff28 = ImageVector.Builder(
            name = "CloudOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(5.54f, 5.54f)
                arcToRelative(6.95f, 6.95f, 0f, false, false, -0.7f, 2.2f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7.5f, 22f)
                horizontalLineToRelative(13f)
                curveToRelative(0.14f, 0f, 0.28f, 0f, 0.42f, -0.02f)
                lineToRelative(3.8f, 3.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(6.4f, 4.27f)
                lineToRelative(14.28f, 14.29f)
                arcToRelative(5.49f, 5.49f, 0f, false, false, -3.03f, -9.76f)
                arcTo(7f, 7f, 0f, false, false, 9.68f, 6.49f)
                close()
            }
        }.build()
        return _CloudOff28!!
    }

@Suppress("ObjectPropertyName")
private var _CloudOff28: ImageVector? = null
