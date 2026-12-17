package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SearchSettings20: ImageVector
    get() {
        if (_SearchSettings20 != null) {
            return _SearchSettings20!!
        }
        _SearchSettings20 = ImageVector.Builder(
            name = "SearchSettings20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.07f, 10.82f)
                arcToRelative(2f, 2f, 0f, false, false, 2.9f, 0f)
                lineToRelative(0.33f, -0.34f)
                curveToRelative(0.3f, 0.14f, 0.58f, 0.31f, 0.84f, 0.52f)
                lineToRelative(-0.13f, 0.42f)
                arcToRelative(2f, 2f, 0f, false, false, 1.46f, 2.52f)
                lineToRelative(0.35f, 0.08f)
                arcToRelative(4.7f, 4.7f, 0f, false, true, 0f, 1.02f)
                lineToRelative(-0.45f, 0.11f)
                arcToRelative(2f, 2f, 0f, false, false, -1.43f, 2.48f)
                lineToRelative(0.15f, 0.56f)
                curveToRelative(-0.25f, 0.2f, -0.53f, 0.36f, -0.82f, 0.5f)
                lineToRelative(-0.34f, -0.36f)
                arcToRelative(2f, 2f, 0f, false, false, -2.9f, 0f)
                lineToRelative(-0.33f, 0.34f)
                curveToRelative(-0.3f, -0.14f, -0.58f, -0.32f, -0.84f, -0.52f)
                lineToRelative(0.13f, -0.42f)
                arcToRelative(2f, 2f, 0f, false, false, -1.46f, -2.52f)
                lineToRelative(-0.35f, -0.08f)
                arcToRelative(4.7f, 4.7f, 0f, false, true, 0f, -1.02f)
                lineToRelative(0.46f, -0.12f)
                arcToRelative(2f, 2f, 0f, false, false, 1.43f, -2.47f)
                lineToRelative(-0.16f, -0.56f)
                curveToRelative(0.25f, -0.2f, 0.53f, -0.36f, 0.82f, -0.5f)
                lineToRelative(0.34f, 0.36f)
                close()
                moveTo(9.5f, 3f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 4.94f, 10.73f)
                lineToRelative(3.41f, 3.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.76f)
                lineToRelative(-0.07f, -0.06f)
                lineToRelative(-3.42f, -3.41f)
                curveToRelative(-0.81f, 0.7f, -1.8f, 1.19f, -2.88f, 1.42f)
                curveToRelative(0.08f, -0.35f, 0.13f, -0.7f, 0.14f, -1.07f)
                arcTo(5.48f, 5.48f, 0f, false, false, 15f, 9.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -11f, -0.22f)
                curveToRelative(-0.34f, 0.1f, -0.68f, 0.23f, -1f, 0.4f)
                verticalLineTo(9.5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 9.5f, 3f)
                close()
                moveToRelative(-4f, 10.57f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _SearchSettings20!!
    }

@Suppress("ObjectPropertyName")
private var _SearchSettings20: ImageVector? = null
