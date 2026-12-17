package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonStarburst32: ImageVector
    get() {
        if (_PersonStarburst32 != null) {
            return _PersonStarburst32!!
        }
        _PersonStarburst32 = ImageVector.Builder(
            name = "PersonStarburst32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.73f, 2.44f)
                arcToRelative(4f, 4f, 0f, false, false, -5.61f, 2.3f)
                lineToRelative(-0.5f, 1.51f)
                arcToRelative(2f, 2f, 0f, false, true, -1.3f, 1.28f)
                lineToRelative(-1.52f, 0.49f)
                arcToRelative(4f, 4f, 0f, false, false, -2.34f, 5.59f)
                lineToRelative(0.72f, 1.43f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 1.8f)
                lineToRelative(-0.74f, 1.43f)
                arcToRelative(4f, 4f, 0f, false, false, 2.3f, 5.61f)
                lineToRelative(1.52f, 0.5f)
                arcToRelative(2f, 2f, 0f, false, true, 1.27f, 1.3f)
                lineToRelative(0.49f, 1.52f)
                arcToRelative(4f, 4f, 0f, false, false, 5.6f, 2.34f)
                lineToRelative(1.42f, -0.72f)
                arcToRelative(2f, 2f, 0f, false, true, 1.8f, 0f)
                lineToRelative(1.44f, 0.74f)
                arcToRelative(4f, 4f, 0f, false, false, 5.6f, -2.3f)
                lineToRelative(0.51f, -1.52f)
                arcToRelative(2f, 2f, 0f, false, true, 1.28f, -1.27f)
                lineToRelative(1.53f, -0.49f)
                arcToRelative(4f, 4f, 0f, false, false, 2.34f, -5.6f)
                lineToRelative(-0.72f, -1.42f)
                arcToRelative(2f, 2f, 0f, false, true, 0.01f, -1.8f)
                lineToRelative(0.73f, -1.44f)
                arcToRelative(4f, 4f, 0f, false, false, -2.3f, -5.6f)
                lineToRelative(-1.51f, -0.51f)
                arcToRelative(2f, 2f, 0f, false, true, -1.28f, -1.28f)
                lineToRelative(-0.49f, -1.53f)
                arcToRelative(4f, 4f, 0f, false, false, -5.59f, -2.34f)
                lineToRelative(-1.43f, 0.72f)
                arcToRelative(2f, 2f, 0f, false, true, -1.8f, -0.01f)
                lineToRelative(-1.43f, -0.73f)
                close()
                moveTo(23f, 18.43f)
                curveToRelative(0f, 3.64f, -3.13f, 6.07f, -7f, 6.07f)
                reflectiveCurveToRelative(-7f, -2.43f, -7f, -6.07f)
                arcTo(2.43f, 2.43f, 0f, false, true, 11.43f, 16f)
                horizontalLineToRelative(9.14f)
                arcTo(2.43f, 2.43f, 0f, false, true, 23f, 18.43f)
                close()
                moveToRelative(-3.25f, -7.68f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, -7.5f, 0f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 7.5f, 0f)
                close()
            }
        }.build()
        return _PersonStarburst32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonStarburst32: ImageVector? = null
