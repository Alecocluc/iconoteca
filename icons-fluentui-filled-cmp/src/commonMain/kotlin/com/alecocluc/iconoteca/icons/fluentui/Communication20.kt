package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Communication20: ImageVector
    get() {
        if (_Communication20 != null) {
            return _Communication20!!
        }
        _Communication20 = ImageVector.Builder(
            name = "Communication20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 11f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 11.1f, 4.6f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.05f)
                arcToRelative(8f, 8f, 0f, true, false, -11.33f, 0f)
                arcTo(0.75f, 0.75f, 0f, false, false, 5.4f, 15.6f)
                arcTo(6.48f, 6.48f, 0f, false, true, 3.5f, 11f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 5.98f, 2.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                arcTo(4.99f, 4.99f, 0f, false, false, 10f, 6f)
                arcToRelative(5f, 5f, 0f, false, false, -3.54f, 8.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                arcTo(3.49f, 3.49f, 0f, false, true, 6.5f, 11f)
                close()
                moveTo(10f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _Communication20!!
    }

@Suppress("ObjectPropertyName")
private var _Communication20: ImageVector? = null
