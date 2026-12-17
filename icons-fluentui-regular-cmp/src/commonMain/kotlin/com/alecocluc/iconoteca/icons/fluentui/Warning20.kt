package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Warning20: ImageVector
    get() {
        if (_Warning20 != null) {
            return _Warning20!!
        }
        _Warning20 = ImageVector.Builder(
            name = "Warning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.37f, 3.56f)
                arcToRelative(3f, 3f, 0f, false, true, 5.26f, 0f)
                lineToRelative(5.5f, 10f)
                arcTo(3f, 3f, 0f, false, true, 15.5f, 18f)
                horizontalLineToRelative(-11f)
                arcToRelative(3f, 3f, 0f, false, true, -2.63f, -4.44f)
                lineToRelative(5.5f, -10f)
                close()
                moveToRelative(4.38f, 0.48f)
                arcToRelative(2f, 2f, 0f, false, false, -3.5f, 0f)
                lineToRelative(-5.5f, 10f)
                arcTo(2f, 2f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, false, 1.75f, -2.96f)
                lineToRelative(-5.5f, -10f)
                close()
                moveTo(10f, 12.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0f, -6.25f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Warning20!!
    }

@Suppress("ObjectPropertyName")
private var _Warning20: ImageVector? = null
