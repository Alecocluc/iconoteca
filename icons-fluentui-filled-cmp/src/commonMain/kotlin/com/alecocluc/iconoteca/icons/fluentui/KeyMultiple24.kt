package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyMultiple24: ImageVector
    get() {
        if (_KeyMultiple24 != null) {
            return _KeyMultiple24!!
        }
        _KeyMultiple24 = ImageVector.Builder(
            name = "KeyMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.9f, 2.08f)
                arcToRelative(5f, 5f, 0f, false, false, -5.83f, 5.78f)
                lineToRelative(-4.85f, 4.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.22f, 0.53f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.69f)
                lineToRelative(1.46f, -1.46f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, 1.45f, -9.52f)
                close()
                moveTo(11f, 7.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 8.5f, 4.61f)
                verticalLineToRelative(2.58f)
                lineToRelative(1.28f, 1.28f)
                curveToRelative(0.29f, 0.3f, 0.29f, 0.77f, 0f, 1.06f)
                lineToRelative(-0.97f, 0.97f)
                lineToRelative(0.97f, 0.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.05f, 1.1f)
                lineToRelative(-3.25f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, -0.02f)
                lineToRelative(-2.75f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.25f, -0.55f)
                verticalLineToRelative(-7.64f)
                arcTo(5.5f, 5.5f, 0f, false, true, 11f, 7.5f)
                close()
                moveToRelative(6.5f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _KeyMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _KeyMultiple24: ImageVector? = null
