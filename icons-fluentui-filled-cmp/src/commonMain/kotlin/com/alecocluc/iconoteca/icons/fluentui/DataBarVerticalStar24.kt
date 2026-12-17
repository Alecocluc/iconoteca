package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataBarVerticalStar24: ImageVector
    get() {
        if (_DataBarVerticalStar24 != null) {
            return _DataBarVerticalStar24!!
        }
        _DataBarVerticalStar24 = ImageVector.Builder(
            name = "DataBarVerticalStar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 3f)
                curveTo(17.01f, 3f, 16f, 4f, 16f, 5.25f)
                verticalLineToRelative(5.92f)
                arcToRelative(6.51f, 6.51f, 0f, false, true, 4.5f, 0.56f)
                verticalLineTo(5.25f)
                curveTo(20.5f, 4f, 19.5f, 3f, 18.25f, 3f)
                close()
                moveTo(14f, 9.25f)
                verticalLineToRelative(2.77f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -1.99f, 8.96f)
                lineToRelative(-0.26f, 0.02f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-9.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                close()
                moveToRelative(-11f, 4f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                verticalLineToRelative(-5.5f)
                close()
                moveToRelative(20f, 4.25f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-4.94f, -3.08f)
                arcToRelative(0.58f, 0.58f, 0f, false, false, -1.12f, 0f)
                lineToRelative(-0.55f, 1.79f)
                horizontalLineToRelative(-1.8f)
                curveToRelative(-0.57f, 0f, -0.8f, 0.75f, -0.35f, 1.1f)
                lineToRelative(1.46f, 1.1f)
                lineToRelative(-0.56f, 1.79f)
                curveToRelative(-0.17f, 0.56f, 0.44f, 1.03f, 0.9f, 0.68f)
                lineToRelative(1.46f, -1.1f)
                lineToRelative(1.46f, 1.1f)
                curveToRelative(0.46f, 0.35f, 1.07f, -0.12f, 0.9f, -0.68f)
                lineToRelative(-0.56f, -1.79f)
                lineToRelative(1.46f, -1.1f)
                curveToRelative(0.46f, -0.35f, 0.22f, -1.1f, -0.35f, -1.1f)
                horizontalLineToRelative(-1.8f)
                lineToRelative(-0.55f, -1.79f)
                close()
            }
        }.build()
        return _DataBarVerticalStar24!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalStar24: ImageVector? = null
