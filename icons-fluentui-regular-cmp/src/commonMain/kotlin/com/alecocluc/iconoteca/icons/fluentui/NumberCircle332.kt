package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle332: ImageVector
    get() {
        if (_NumberCircle332 != null) {
            return _NumberCircle332!!
        }
        _NumberCircle332 = ImageVector.Builder(
            name = "NumberCircle332",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                close()
                moveToRelative(12.31f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.94f)
                curveToRelative(1.58f, 0f, 2.75f, -1.18f, 2.75f, -2.5f)
                reflectiveCurveTo(17.83f, 10f, 16.25f, 10f)
                curveToRelative(-0.92f, 0f, -1.66f, 0.34f, -2.2f, 0.7f)
                arcToRelative(4.48f, 4.48f, 0f, false, false, -0.77f, 0.68f)
                arcToRelative(1f, 1f, 0f, false, true, -1.56f, -1.26f)
                lineToRelative(0.01f, -0.01f)
                lineToRelative(0.02f, -0.03f)
                arcToRelative(3.44f, 3.44f, 0f, false, true, 0.3f, -0.32f)
                curveToRelative(0.21f, -0.2f, 0.5f, -0.45f, 0.88f, -0.71f)
                arcTo(5.89f, 5.89f, 0f, false, true, 16.25f, 8f)
                curveTo(18.8f, 8f, 21f, 9.95f, 21f, 12.5f)
                curveToRelative(0f, 1.44f, -0.7f, 2.69f, -1.77f, 3.5f)
                arcTo(4.38f, 4.38f, 0f, false, true, 21f, 19.5f)
                curveToRelative(0f, 2.55f, -2.2f, 4.5f, -4.75f, 4.5f)
                arcToRelative(5.89f, 5.89f, 0f, false, true, -4.2f, -1.76f)
                arcToRelative(5.18f, 5.18f, 0f, false, true, -0.3f, -0.32f)
                lineToRelative(-0.02f, -0.03f)
                verticalLineToRelative(-0.01f)
                curveToRelative(-0.01f, 0f, 0f, 0f, 0f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1.55f, -1.26f)
                lineToRelative(0.03f, 0.04f)
                lineToRelative(0.14f, 0.15f)
                curveToRelative(0.14f, 0.13f, 0.34f, 0.3f, 0.6f, 0.49f)
                curveToRelative(0.54f, 0.36f, 1.28f, 0.7f, 2.2f, 0.7f)
                curveToRelative(1.58f, 0f, 2.75f, -1.18f, 2.75f, -2.5f)
                reflectiveCurveTo(17.83f, 17f, 16.25f, 17f)
                horizontalLineToRelative(-0.94f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _NumberCircle332!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle332: ImageVector? = null
