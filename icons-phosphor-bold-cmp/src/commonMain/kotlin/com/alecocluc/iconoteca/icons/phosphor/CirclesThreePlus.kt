package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CirclesThreePlus: ImageVector
    get() {
        if (_CirclesThreePlus != null) {
            return _CirclesThreePlus!!
        }
        _CirclesThreePlus = ImageVector.Builder(
            name = "CirclesThreePlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(78f, 36f)
                arcToRelative(42f, 42f, 0f, true, false, 42f, 42f)
                arcTo(42f, 42f, 0f, false, false, 78f, 36f)
                close()
                moveToRelative(0f, 60f)
                arcTo(18f, 18f, 0f, true, true, 96f, 78f)
                arcTo(18f, 18f, 0f, false, true, 78f, 96f)
                close()
                moveToRelative(100f, 24f)
                arcToRelative(42f, 42f, 0f, true, false, -42f, -42f)
                arcTo(42f, 42f, 0f, false, false, 178f, 120f)
                close()
                moveToRelative(0f, -60f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 178f, 60f)
                close()
                moveTo(78f, 136f)
                arcToRelative(42f, 42f, 0f, true, false, 42f, 42f)
                arcTo(42f, 42f, 0f, false, false, 78f, 136f)
                close()
                moveToRelative(0f, 60f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 78f, 196f)
                close()
                moveToRelative(142f, -18f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(190f)
                verticalLineToRelative(18f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(190f)
                horizontalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(18f)
                verticalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                arcTo(12f, 12f, 0f, false, true, 220f, 178f)
                close()
            }
        }.build()
        return _CirclesThreePlus!!
    }

@Suppress("ObjectPropertyName")
private var _CirclesThreePlus: ImageVector? = null
